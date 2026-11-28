
# Database Connectivity — TCP, Telnet, DBeaver, JDBC & Database Sessions

## 1. Overview

When an application connects to a database, multiple layers are involved:

1. Operating System establishes network communication using TCP.
2. JDBC Driver communicates with the database using its wire protocol.
3. Database Server authenticates the user.
4. Database Server initializes a database session.
5. JDBC Driver creates and returns a client-side `Connection` object.

These are related steps, but they are not the same thing.

---

## 2. TCP Connection

A TCP connection is a network-level communication channel between two endpoints.

Example:

- Client: Machine running DBeaver or Spring Boot.
- Server: Machine running PostgreSQL.
- PostgreSQL default port: `5432`.

The application requests the operating system to establish a TCP connection.

The OS networking stack performs the TCP three-way handshake.

### TCP Three-Way Handshake

```text
Client                                  Server
  |                                       |
  |--------------- SYN ----------------->|
  |<-------------- SYN-ACK ---------------|
  |--------------- ACK ----------------->|
  |                                       |
  |         TCP connection established   |
```

At this point, TCP connectivity is established.

**Important:** TCP connection success does not mean database authentication is successful.

---

## 3. What Happens When We Use Telnet?

Example:

```bash
telnet 10.121.11.123 5432
```

Telnet attempts to establish a TCP connection with the specified IP address and port.

### What Telnet verifies

- Whether the target IP and port are reachable.
- Whether a TCP connection can be established.
- Whether something accepts the TCP connection on that port.

### What Telnet does NOT verify

- Database username and password.
- Database authentication.
- Whether the requested database exists.
- Whether the user has database permissions.
- Whether SQL queries can be executed.
- Whether a usable PostgreSQL database session has been initialized.

**Important:** Telnet does not return a JDBC Connection object. It establishes a TCP socket connection.

### Internal Flow During Telnet

```text
Your Machine                         Database Server
     |                                      |
     |------ TCP SYN ---------------------->|
     |<----- TCP SYN-ACK -------------------|
     |------ TCP ACK ---------------------->|
     |                                      |
     |       TCP connection established    |
     |                                      |
     |       No PostgreSQL authentication  |
     |       No database session setup     |
```

The OS establishes the TCP socket connection through Telnet socket APIs.

PostgreSQL may allocate a connection handler/backend when accepting the TCP connection, but that does not mean PostgreSQL session initialization has completed.

---

## 4. What Happens When We Use curl?

Example:

```bash
curl -v telnet://10.121.11.123:5432
```

Here, `telnet://` is a URL scheme that tells curl to open a raw TCP connection to the specified host and port.

It does not mean that you are logging into PostgreSQL using the Telnet protocol.

Example successful output:

```text
* Trying 10.121.11.123:5432...
* Connected to 10.121.11.123 port 5432
```

Meaning:

- TCP connection established.
- Something accepted the connection on port 5432.
- PostgreSQL authentication has NOT been verified.

### Common Connection Errors

**Connection refused:**

```text
connect to 10.121.11.123 port 5432 failed:
Connection refused
```

Possible reasons:
- PostgreSQL is not running.
- PostgreSQL is not listening on port 5432.
- A firewall or network device actively rejected the connection.

**Connection timed out:**

```text
Connection timed out
```

Possible reasons:
- Firewall silently drops packets.
- Network routing issue.
- Server is unreachable.
- Network security policy blocks the connection.

---

## 5. What Happens When We Create a DBeaver Connection?

Suppose we configure the following PostgreSQL connection:

```text
Host     : 10.121.11.123
Port     : 5432
Database : recon_db
Username : postgres
Password : password123
```

When we click **Test Connection**, DBeaver uses the PostgreSQL JDBC driver.

Internally, the process is:

1. DBeaver passes the connection configuration to the JDBC driver.
2. JDBC driver asks the OS to establish a TCP connection.
3. TCP three-way handshake takes place.
4. JDBC driver communicates with PostgreSQL using the PostgreSQL wire protocol.
5. PostgreSQL receives startup information, including username and database name.
6. PostgreSQL authenticates the user.
7. PostgreSQL checks database connection authorization.
8. PostgreSQL initializes the database session.
9. PostgreSQL sends successful protocol responses, including `ReadyForQuery`.
10. JDBC driver creates and returns a client-side `Connection` object.
11. DBeaver reports successful connection.

### Internal Connection Flow

```text
DBeaver
   |
   v
JDBC Driver
   |
   v
Operating System
   |
   v
TCP Connection Establishment
   |
   v
PostgreSQL Server
   |
   v
PostgreSQL Authentication
   |
   v
Database Session Initialization
   |
   v
Successful Protocol Response
   |
   v
JDBC Driver creates Connection object
   |
   v
DBeaver: Connection Successful
```

**Important:** The database server does not return a Java JDBC Connection object. The JDBC driver creates that object on the client side.

---

## 6. Difference Between TCP Connection, Database Session and JDBC Connection

These three concepts are related but different.

| Concept          | Created / Managed By | Purpose                                      |
|------------------|----------------------|----------------------------------------------|
| TCP Socket       | OS networking APIs   | Network communication                        |
| Database Session | Database Server      | Maintains authenticated client context       |
| JDBC Connection  | JDBC Driver          | Client-side Java API for database operations |

### TCP Socket

- Represents network-level communication.
- Established through OS socket APIs.
- Does not itself perform database authentication.

### Database Session

- Maintained on the database server.
- Associated with an authenticated user and database.
- Maintains session state, transaction state and other context.
- Used to execute SQL statements.

### JDBC Connection Object

- Created by the JDBC driver.
- Represents the client-side database connection.
- Used by Java applications to execute SQL queries.
- Communicates with the database through the established network connection.

---

## 7. Does Authentication Happen for Every Query?

**No. Authentication normally happens once per physical database connection.**

Suppose an application establishes a PostgreSQL connection.

```text
Application                    PostgreSQL
     |                              |
     |------ TCP Connection ------->|
     |                              |
     |------ Authentication ------>|
     |<----- Authentication OK -----|
     |                              |
     |------ Session Initialized -->|
     |                              |
```

Now the application executes multiple queries:

```sql
SELECT * FROM employee;

SELECT * FROM department;

UPDATE employee
SET salary = 50000
WHERE id = 1;
```

The existing authenticated database session is reused.

```text
Application                    PostgreSQL
     |                              |
     |------ SELECT employee ----->|
     |<----- Query Result ----------|
     |                              |
     |------ SELECT department --->|
     |<----- Query Result ----------|
     |                              |
     |------ UPDATE employee ----->|
     |<----- Command Success -------|
```

There is no repeated authentication for each query.

However, PostgreSQL still checks applicable permissions and other rules when executing SQL statements.

### When Does Authentication Happen Again?

| Scenario                                          | Authentication Again? |
|---------------------------------------------------|-----------------------|
| Execute another SELECT                            | No                    |
| Execute UPDATE                                    | No                    |
| Execute DELETE                                    | No                    |
| Execute COMMIT                                    | No                    |
| Reuse existing JDBC connection                    | No                    |
| Close physical connection and establish a new one | Yes                   |
| Another application establishes a new connection  | Yes                   |

---

## 8. How Does Kaspersky Come Into the Picture?

Kaspersky is endpoint security software that can provide firewall and network traffic filtering.

During TCP connection establishment:

1. Application initiates a connection.
2. OS networking stack handles TCP communication.
3. Kaspersky firewall may inspect the traffic.
4. Network firewall may also inspect the traffic.
5. If permitted, packets continue towards the database server.
6. If blocked, connection establishment may fail.

### Example

```text
DBeaver
   |
   v
JDBC Driver
   |
   v
Operating System
   |
   v
Kaspersky Firewall (if applicable)
   |
   v
Network Firewall / Routing
   |
   v
PostgreSQL Server
```

**Important:** Kaspersky is not necessarily involved in every TCP connection. Its involvement depends on the enabled security features and configuration.

---

## 9. How Does Spring Boot with HikariCP Work?

In Spring Boot, HikariCP is commonly used as the JDBC connection pool.

Example configuration:

```properties
spring.datasource.hikari.maximum-pool-size=10
```

This means HikariCP can maintain up to 10 physical database connections in the pool.

### Internal Flow

```text
Spring Boot Application
          |
          v
     HikariCP Pool
          |
     +----+----+
     |    |    |
     v    v    v
 Connection 1  Connection 2 ... Connection 10
     |    |    |
     v    v    v
      PostgreSQL Server
          |
          v
  Database Sessions
```

### How It Works

1. HikariCP establishes physical connections with PostgreSQL.
2. Authentication happens when each physical connection is established.
3. PostgreSQL maintains corresponding database sessions.
4. HikariCP keeps established connections in the pool.
5. When a service needs a connection, HikariCP provides an available connection.
6. The service executes queries using the existing authenticated session.
7. After execution, the connection is returned to the pool.
8. The physical connection normally remains open for reuse.

**Important:** Returning a connection to HikariCP does not necessarily close the physical database connection. It generally makes the connection available for reuse.

Authentication does not happen again every time a service borrows an existing pooled connection.

---

## 10. Practical Database Connectivity Troubleshooting

Suppose DBeaver or Spring Boot cannot connect to PostgreSQL.

We can troubleshoot in the following order.

### Step 1: Check TCP Connectivity

```bash
curl -v telnet://10.121.11.123:5432
```

Alternatively:

```bash
nc -vz 10.121.11.123 5432
```

These commands check TCP connectivity.

### Step 2: Check PostgreSQL Connectivity and Authentication

```bash
psql -h 10.121.11.123 -p 5432 -U postgres -d recon_db
```

This attempts to establish a PostgreSQL connection using the PostgreSQL protocol and authenticate the user.

### Step 3: Test Using DBeaver

Configure:
- Host
- Port
- Database
- Username
- Password

Click **Test Connection**.

DBeaver uses JDBC to establish an authenticated database connection.

---

## 11. Final Comparison

| Operation               | TCP Connection | DB Authentication | DB Session           | JDBC Connection Object       |
|-------------------------|----------------|-------------------|----------------------|------------------------------|
| `telnet IP PORT`        | Yes            | No                | No completed session | No                           |
| `curl telnet://IP:PORT` | Yes            | No                | No completed session | No                           |
| `nc -vz IP PORT`        | Yes            | No                | No completed session | No                           |
| `psql`                  | Yes            | Yes               | Yes                  | No Java object               |
| DBeaver Test Connection | Yes            | Yes               | Yes                  | Yes, internally through JDBC |
| Spring Boot JDBC        | Yes            | Yes               | Yes                  | Yes                          |

---

## 12. Important Concepts to Remember

1. **TCP Connection:** Network communication between client and server, established using the OS networking stack.

2. **Telnet:** Checks whether a TCP connection can be established with a particular IP and port.

3. **Kaspersky:** Can filter or block network communication through its endpoint security and firewall features.

4. **Database Authentication:** Happens when establishing a new physical database connection.

5. **Database Session:** Created and maintained on the database server after successful startup and authentication.

6. **JDBC Connection Object:** Created on the client side by the JDBC driver, not returned by the database server.

7. **Query Execution:** Multiple SQL queries can execute within the same authenticated database session without repeating authentication.

8. **HikariCP:** Maintains and reuses physical database connections to avoid establishing a new connection for every database operation.

### Most Important Flow

```text
Application
    |
    v
JDBC Driver
    |
    v
Operating System
    |
    v
TCP Connection
    |
    v
Database Server
    |
    v
Authentication
    |
    v
Database Session Initialization
    |
    v
JDBC Connection Object
    |
    v
SQL Query Execution
    |
    v
Query Result
```

**Remember:**

- Telnet = TCP connectivity check.
- JDBC = Database connectivity and communication.
- Database Session = Server-side authenticated context.
- JDBC Connection = Client-side Java representation of the connection.
- HikariCP = Connection pooling and reuse.
