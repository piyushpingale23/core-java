# Jenkins – CI/CD Pipeline Notes

## 1. What is Jenkins?

Jenkins is an open-source automation server used to automate software development workflows.

It is commonly used for:

- **CI (Continuous Integration)** – Automatically build and test code when changes are committed.
- **CD (Continuous Delivery/Deployment)** – Automate software release and deployment.
- Automating builds, testing, security scans, packaging and deployments.

### Without Jenkins

```text
Developer
   |
   v
Pull Code from Git
   |
   v
Compile Application
   |
   v
Run Tests
   |
   v
Create JAR
   |
   v
Deploy Application
```

### With Jenkins

```text
Developer Pushes Code
        |
        v
      GitLab
        |
        v
      Jenkins
        |
        v
     Pipeline
        |
        +---- Checkout Code
        +---- Build
        +---- Test
        +---- Security Scans
        +---- Docker Build
        +---- Deployment
```

**Jenkins automates repetitive software development, build, testing and delivery processes.**

---

# 2. Jenkins Architecture

Jenkins primarily uses a Controller-Agent architecture.

```text
                  Jenkins
                     |
          +----------+----------+
          |                     |
     Controller               Agents
```

## 2.1 Jenkins Controller

The Jenkins Controller is the central management component.

It is responsible for:

- Jenkins UI (Web Interface)
- Managing Jobs and Pipeline definitions
- Scheduling Builds
- Managing Credentials and Plugins
- Maintaining Build history and metadata
- Assigning execution tasks to Agents

**Controller = Orchestration and Central Management Component.**

## 2.2 Jenkins Agent

A Jenkins Agent is a machine, VM or container where Jenkins executes build-related tasks.

Examples:

- `./gradlew clean build`
- `docker build`
- `docker push`
- `npm build`
- `kubectl apply`
- Gitleaks scanning
- OWASP Dependency-Check
- SonarScanner

```text
       Jenkins Controller
               |
        Assigns Execution
               |
               v
          Jenkins Agent
               |
      +--------+--------+
      |        |        |
    Gradle   Docker  Gitleaks
```

**Agent = Execution of Pipeline tasks.**

### Controller vs Agent

| Controller                      | Agent                   |
|---------------------------------|-------------------------|
| Manages Jenkins                 | Executes assigned tasks |
| Schedules Builds                | Runs build commands     |
| Manages Jobs and Pipelines      | Executes Pipeline steps |
| Manages Credentials and Plugins | Uses required tools     |
| Maintains Build metadata        | Produces build outputs  |

---

# 3. Jenkins Job, Pipeline, Build, Stage and Step

These are important Jenkins concepts.

## 3.1 Jenkins Folder

A Folder is used to organize Jenkins Jobs.

```text
Jenkins
   |
   +---- frp
           |
           +---- core-java
```

Folders help organize Jobs according to projects, teams or applications.

## 3.2 Jenkins Job

A Job is an executable unit configured in Jenkins.

A Job can:

- Execute a Pipeline.
- Run shell commands.
- Build a project.
- Run tests.
- Perform deployment.

Example:

```text
Jenkins
   |
   +---- frp (Folder)
           |
           +---- core-java (Job)
```

## 3.3 Jenkins Pipeline

A Pipeline defines the sequence of automation steps Jenkins executes to build, test, scan, package and deploy an application.

It is typically defined using a `Jenkinsfile`.

```text
Pipeline
   |
   +---- Checkout Code
   +---- Build
   +---- Test
   +---- Security Scan
   +---- Docker Build
   +---- Deploy
```

Two main Pipeline types:

- Declarative Pipeline
- Scripted Pipeline

## 3.4 Jenkins Build

A Build is one execution of a Jenkins Job.

```text
core-java (Job)
   |
   +---- Build #1
   +---- Build #2
   +---- Build #3
   +---- Build #4
   +---- Build #5
```

Each Build has its own:

- Build number
- Build status
- Console output
- Execution results
- Build history

**Job = Definition of what Jenkins executes.**

**Build = One execution of that Job.**

## 3.5 Jenkins Stage

A Stage represents a logical phase of a Pipeline.

Example:

```text
Build #5
   |
   +---- Checkout
   +---- Build
   +---- Security Scans
   +---- Docker Build
   +---- Deploy
```

A Stage can contain multiple Steps.

## 3.6 Jenkins Step

A Step is an individual action executed within a Stage.

```groovy
stage('Build') {
    steps {
        sh './gradlew clean build'
    }
}
```

Here:

- `Build` = Stage
- `steps` = Container for Pipeline actions
- `sh` = Jenkins Pipeline Step
- `./gradlew clean build` = Shell command

**Stage = Logical phase.**

**Step = Individual action inside a Stage.**

---

# 4. Jenkins Pipeline Types

There are two main ways to define a Jenkins Pipeline:

1. Declarative Pipeline
2. Scripted Pipeline

## 4.1 Declarative Pipeline

Declarative Pipeline is a structured and commonly recommended approach for most CI/CD workflows.

It follows a predefined syntax, making Pipelines easier to read and maintain.

### Declarative Pipeline Structure

```text
pipeline
   |
   +---- agent
   +---- environment
   +---- parameters
   +---- options
   +---- triggers
   +---- stages
   |       |
   |       +---- stage
   |       |       |
   |       |       +---- steps
   |       |
   |       +---- stage
   |               |
   |               +---- steps
   |
   +---- post
```

### Basic Declarative Pipeline

```groovy
pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                echo 'Checkout source code'
            }
        }
        stage('Build') {
            steps {
                echo 'Build application'
            }
        }
        stage('Test') {
            steps {
                echo 'Run tests'
            }
        }
    }
    post {
        always {
            echo 'Pipeline execution completed'
        }
    }
}
```

### Declarative Pipeline Components

| Component     | Purpose                               |
|---------------|---------------------------------------|
| `pipeline`    | Defines the Declarative Pipeline      |
| `agent`       | Specifies where execution takes place |
| `stages`      | Contains Pipeline stages              |
| `stage`       | Defines a logical phase               |
| `steps`       | Contains actions to execute           |
| `environment` | Defines environment variables         |
| `parameters`  | Defines user-provided inputs          |
| `options`     | Configures Pipeline execution         |
| `triggers`    | Defines automatic execution triggers  |
| `post`        | Defines actions after execution       |

### 1. agent

Specifies where the Pipeline or Stage should execute.

```groovy
agent any
```

Other common forms:

```groovy
agent none
```

```groovy
agent {
    label 'linux'
}
```

```groovy
agent {
    docker {
        image 'gradle:8.14'
    }
}
```

- `any` – Any available eligible Agent.
- `none` – No global Agent; individual Stages can define their own Agents.
- `label` – Selects an Agent using its label.
- `docker` – Executes within a Docker-based environment.

### 2. environment

Defines environment variables globally or at the Stage level.

```groovy
environment {
    APP_NAME = 'core-java'
    APP_VERSION = '1.0.0'
}
```

Usage:

```groovy
echo "${APP_NAME}"
echo "${APP_VERSION}"
```

### 3. parameters

Allows users to provide input before triggering a Build.

```groovy
parameters {
    string(
        name: 'BRANCH_NAME',
        defaultValue: 'main',
        description: 'Git branch to build'
    )
}
```

Usage:

```groovy
echo "Branch: ${params.BRANCH_NAME}"
```

Examples:

- Branch name
- Environment
- Release version
- Deployment target

### 4. post

Defines actions to execute after Pipeline execution based on the result.

```groovy
post {
    always {
        echo 'Executed regardless of outcome'
    }
    success {
        echo 'Build successful'
    }
    failure {
        echo 'Build failed'
    }
    unstable {
        echo 'Build is unstable'
    }
    aborted {
        echo 'Build was aborted'
    }
    cleanup {
        echo 'Cleanup'
    }
}
```

| Condition  | Meaning                                         |
|------------|-------------------------------------------------|
| `always`   | Executes regardless of outcome                  |
| `success`  | Executes when Pipeline succeeds                 |
| `failure`  | Executes when Pipeline fails                    |
| `unstable` | Executes when Pipeline is unstable              |
| `aborted`  | Executes when Pipeline is aborted               |
| `cleanup`  | Executes after other applicable post conditions |

---

## 4.2 Scripted Pipeline

Scripted Pipeline is based on Groovy scripting and Jenkins Pipeline APIs.

It provides more flexibility for complex logic and does not follow the same predefined structure as Declarative Pipeline.

### Basic Scripted Pipeline

```groovy
node {
    stage('Checkout') {
        echo 'Checkout source code'
    }
    stage('Build') {
        echo 'Build application'
    }
    stage('Test') {
        echo 'Run tests'
    }
}
```

## 4.3 What is `node` vs `agent`?

| `node`                                 | `agent`                                          |
|----------------------------------------|--------------------------------------------------|
| Commonly used in Scripted Pipeline     | Used in Declarative Pipeline                     |
| Allocates execution node and workspace | Specifies execution environment                  |
| Used inside Groovy-based code          | Used within Declarative structure                |
| Supports node labels                   | Supports labels, Docker and other configurations |

### Scripted Pipeline – `node`

```groovy
node {
    stage('Build') {
        sh './gradlew clean build'
    }
}
```

- `node` requests an execution node.
- Jenkins allocates an available node.
- Jenkins provides a workspace.
- Commands execute on that node.

### Declarative Pipeline – `agent`

```groovy
pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                sh './gradlew clean build'
            }
        }
    }
}
```

- `agent any` specifies an eligible execution node.
- Jenkins allocates the execution environment.
- Pipeline Steps execute in that environment.

**In Declarative Pipeline, `agent` defines execution placement. In Scripted Pipeline, `node` commonly allocates the execution node and workspace.**

---

# 5. Jenkins Infrastructure – How Everything Connects

Suppose your organization has Jenkins for the FRP project.

```text
                       Jenkins
                          |
                +---------+---------+
                |                   |
           Controller             Agents
                |
              Folder
                |
                +---- frp
                       |
                      -+-
                       |   
                   core-java
                       |
                      Job
                       |
                     Builds
```

### Understanding the hierarchy

| Component  | Example                      | Purpose                |
|------------|------------------------------|------------------------|
| Jenkins    | Jenkins Server               | Automation platform    |
| Controller | Jenkins Controller           | Manages execution      |
| Agent      | Linux VM                     | Executes commands      |
| Folder     | `frp`                        | Organizes Jobs         |
| Job        | `core-java`                  | Executable unit        |
| Pipeline   | `Jenkinsfile`                | Defines workflow       |
| Build      | `#5`                         | One execution of a Job |
| Stage      | `Build`                      | Logical phase          |
| Step       | `sh './gradlew clean build'` | Individual action      |

### Build History

```text
Jenkins
   |
   +---- frp
           |
           +---- core-java
                   |
                   +---- Build #1
                   +---- Build #2
                   +---- Build #3
                   +---- Build #4
                   +---- Build #5
```

Each Build represents an execution of the `core-java` Job.

---

# 6. What is a Jenkinsfile?

A `Jenkinsfile` is a text file that defines a Jenkins Pipeline.

It is commonly stored within the application's Git repository.

The Jenkinsfile defines the workflow Jenkins should execute.

For example:

- Checkout code
- Build application
- Run tests
- Scan for secrets
- Scan dependencies
- Analyze source code
- Build Docker images
- Push images
- Deploy images

### Why keep Jenkinsfile in Git?

This approach is called **Pipeline as Code**.

Instead of manually configuring every Pipeline step in Jenkins UI, we define the Pipeline using code and store it in Git.

Advantages:

- Version control
- Code reviews
- Change history
- Reusability
- Easier maintenance

```text
Developer
   |
   v
Git Repository
   |
   +---- Application Code
   |
   +---- Jenkinsfile
            |
            v
          Jenkins
            |
            v
      Pipeline Execution
```

**Pipeline as Code = Defining CI/CD workflows as code, usually in a Jenkinsfile stored in Git.**

---

# 7. How Jenkins Executes a Pipeline

Suppose you have a Jenkins Job named `core-java` containing a Jenkinsfile.

### Execution Flow

```text
Developer Pushes Code
        |
        v
      GitLab
        |
        | Webhook / Trigger
        v
   Jenkins Controller
        |
        v
    core-java
        |
        v
      Build #5
        |
        v
  Jenkins Reads Jenkinsfile
        |
        v
   Pipeline Execution
        |
        v
     Jenkins Agent
        |
        +---- Checkout Code
        +---- Build
        +---- Test
        +---- Security Scans
        +---- Docker Build
        +---- Deployment
```

### Step-by-step

1. Developer pushes code to GitLab.
2. GitLab may notify Jenkins through a webhook, or Jenkins may discover changes through SCM polling or another trigger.
3. Jenkins triggers the configured Job.
4. Jenkins creates a Build.
5. Jenkins retrieves the Jenkinsfile.
6. Jenkins evaluates the Pipeline.
7. Jenkins allocates the required Agent.
8. Agent executes Pipeline Steps.
9. Jenkins tracks execution and Build results.
10. Jenkins displays results in UI and Console Output.

**Controller coordinates execution, while the allocated execution environment runs the actual Pipeline commands.**

---

# 8. CI/CD Pipeline – Understanding the Workflow

## 8.1 What is CI (Continuous Integration)?

Continuous Integration is the practice of frequently integrating code changes into a shared repository and automatically validating those changes.

A CI Pipeline commonly performs:

- Code checkout
- Compilation
- Unit testing
- Code analysis
- Dependency scanning
- Build artifact generation

```text
Developer
   |
   v
Commit / Push
   |
   v
Git Repository
   |
   v
Jenkins
   |
   +---- Checkout
   +---- Build
   +---- Test
   +---- Security Scans
   +---- Artifact Generation
```

The goal is to identify problems as early as possible.

## 8.2 What is CD?

CD can refer to Continuous Delivery or Continuous Deployment.

### Continuous Delivery

The application is automatically built, tested and prepared for release.

Production deployment may require manual approval.

```text
Code
 |
 v
Build
 |
 v
Test
 |
 v
Security Scan
 |
 v
Package
 |
 v
Release Ready
 |
 v
Manual Approval
 |
 v
Production Deployment
```

### Continuous Deployment

Every change that passes the required automated validation is automatically deployed to production.

```text
Code
 |
 v
Build
 |
 v
Test
 |
 v
Security Scan
 |
 v
Package
 |
 v
Automated Production Deployment
```

- **Continuous Delivery = Software is ready for deployment, often with a manual release decision.**
- **Continuous Deployment = Software is automatically deployed after passing required checks.**

---

# 9. Security Tools Used in Jenkins

A CI/CD Pipeline can integrate different security tools.

The following tools have different purposes:

1. Gitleaks
2. OWASP Dependency-Check
3. SonarQube

They do not replace each other.

## 9.1 Gitleaks – Secret Detection

Gitleaks is a secret-scanning tool used to identify potentially exposed secrets in source code and Git repositories.

### What is a Secret?

A secret is sensitive information used to authenticate or authorize access to systems.

Examples:

- Passwords
- API keys
- Access tokens
- Private keys
- Database credentials

### Example of Accidentally Committed Secret

```java
public class DatabaseConfig {
    private String username = "admin";
    private String password = "mySecretPassword123";
}
```

If this code is committed to Git, the password may be exposed to anyone who can access the repository.

Gitleaks can identify patterns that may represent secrets.

### What does Gitleaks Scan?

Depending on configuration:

- Source code
- Working directory files
- Git commits
- Git history
- Specific commit ranges

### Gitleaks Workflow

```text
Developer Commits Code
        |
        v
    Git Repository
        |
        v
      Jenkins
        |
        v
     Gitleaks
        |
        v
    Scan for Secrets
        |
       +---+---+
       |       |
     Found  Not Found
       |       |
      Fail    Pass
```

**Gitleaks answers: Did we expose secrets in our code or repository?**

---

## 9.2 OWASP Dependency-Check – Software Composition Analysis (SCA)

OWASP Dependency-Check is a Software Composition Analysis (SCA) tool that identifies potentially vulnerable dependencies used by an application.

### What is a Dependency?

A dependency is an external library or software component that an application uses.

For example, a Spring Boot application may use:

- Spring Boot libraries
- Jackson
- Hibernate
- Apache Commons
- Log4j

```text
Spring Boot Application
        |
        +---- Spring Boot
        +---- Jackson
        +---- Hibernate
        +---- Apache Commons
        +---- Other Dependencies
```

### What is a Vulnerability?

A vulnerability is a security weakness in software that could potentially be exploited by an attacker.

Examples:

- SQL Injection
- Remote Code Execution
- Authentication Bypass
- Denial of Service
- Information Disclosure

A vulnerability may exist in application code or an external library.

### What is CVE?

CVE stands for **Common Vulnerabilities and Exposures**.

CVE provides standardized identifiers for publicly disclosed security vulnerabilities.

Example:

```text
CVE-YYYY-NNNNN
```

A CVE identifier helps developers and security teams refer to a specific vulnerability.

### What does OWASP Dependency-Check do?

1. Identifies application dependencies.
2. Attempts to identify corresponding software components.
3. Checks available vulnerability information.
4. Reports dependencies associated with known vulnerabilities.
5. Generates a report containing findings.

### Example Workflow

```text
Application Dependencies
        |
        v
OWASP Dependency-Check
        |
        v
Identify Components
        |
        v
Check Known Vulnerabilities
        |
        v
Generate Report
```

**OWASP Dependency-Check answers: Are our external dependencies associated with known vulnerabilities?**

---

## 9.3 SonarQube – Code Quality and Security Analysis

SonarQube is a code quality and security analysis platform.

It analyzes source code to identify potential problems without executing the application during the static analysis itself.

This type of security-focused analysis is commonly referred to as Static Application Security Testing (SAST).

### What does SonarQube Check?

**1. Bugs**

Potential defects that may cause incorrect behavior.

Examples:

- Null pointer risks
- Incorrect conditions
- Resource leaks
- Unreachable code
- Incorrect exception handling

**2. Security Vulnerabilities**

Potential security weaknesses detected through static code analysis.

Examples:

- SQL Injection
- Insecure deserialization
- Weak cryptography
- Insecure coding practices

**3. Code Smells**

Code patterns that may indicate maintainability or design problems.

Examples:

- Large methods
- Duplicate code
- High complexity
- Poor code structure
- Excessive nesting

A code smell is not necessarily a bug or vulnerability.

**4. Code Coverage**

Code coverage indicates how much of the code is exercised by tests.

Java commonly uses JaCoCo to generate test coverage reports.

SonarQube can consume coverage reports generated by tools such as JaCoCo.

**SonarQube does not execute unit tests to generate coverage. Testing and coverage tools generate the reports, which SonarQube can analyze.**

### SonarQube Architecture

```text
         Jenkins Pipeline
                |
                v
           SonarScanner
                |
                | Analyzes Source Code
                | Sends Analysis
                v
           SonarQube Server
                |
          +-----+-----+
          |           |
      Dashboard   Analysis Results
          |
          v
      Quality Gate
```

### SonarScanner

SonarScanner performs or coordinates source code analysis and sends analysis results to SonarQube Server.

For Java projects, analysis may also use compiled classes and test/coverage reports.

### SonarQube Server

Processes and stores analysis results and provides dashboards, reports and quality metrics.

### Quality Gate

A Quality Gate evaluates analysis results against configured conditions.

Examples:

- New bugs
- New vulnerabilities
- Code coverage
- Code duplication
- Maintainability metrics

```text
Source Code
    |
    v
SonarScanner
    |
    v
SonarQube Server
    |
    v
Quality Gate
    |
   +---+---+
   |       |
  Pass    Fail
   |       |
Continue  Stop / Fail Pipeline
```

**SonarQube answers: Does our source code meet the configured code quality and security standards?**

---

# 10. Gitleaks vs OWASP Dependency-Check vs SonarQube

All three tools are security-related, but they target different areas.

| Tool                   | Purpose                                 | What it checks                                      |
|------------------------|-----------------------------------------|-----------------------------------------------------|
| Gitleaks               | Secret Detection                        | Passwords, API keys, tokens, private keys           |
| OWASP Dependency-Check | SCA                                     | External libraries and known vulnerabilities        |
| SonarQube              | Code Quality + Security Analysis (SAST) | Source code bugs, security patterns and code smells |

### Example

Suppose you have a Spring Boot application.

| Scenario                                       | Tool                   |
|------------------------------------------------|------------------------|
| Database password committed to Git             | Gitleaks               |
| Jackson library has a known vulnerability      | OWASP Dependency-Check |
| Java method has a possible SQL Injection issue | SonarQube              |
| Java method is unnecessarily complex           | SonarQube              |
| API token committed to Git                     | Gitleaks               |
| External library has a known CVE               | OWASP Dependency-Check |

### Visual Comparison

```text
                 Application
                      |
          +-----------+-----------+
          |           |           |
          v           v           v
      Gitleaks      OWASP     SonarQube
                 Dependency-
                   Check
          |           |           |
          v           v           v
       Secrets     Libraries   Source Code
          |           |           |
          v           v           v
      Credentials   CVEs      Bugs / Security /
                                Code Smells
```

---

# 11. How These Tools Work Together in Jenkins

A Jenkins CI Pipeline can integrate these tools at different stages.

```text
Developer Pushes Code
        |
        v
      GitLab
        |
        v
      Jenkins
        |
        v
   Checkout Code
        |
        v
   Gitleaks Scan
        |
        v
   Gitleaks Security Gate
        |
        v
   Build Application
        |
        v
   OWASP Dependency-Check
        |
        v
   Publish OWASP Report
        |
        v
   OWASP Security Gate
        |
        v
   SonarQube Analysis
        |
        v
   SonarQube Quality Gate
        |
        v
   Docker Build
        |
        v
   Trivy Image Scan
        |
        v
   Publish Docker Image
        |
        v
   Deployment
```

**Each tool validates a different part of the software delivery process.**

---

# 12. What is a Security Gate?

A Security Gate is a decision point in the Pipeline that determines whether execution should continue based on security-related checks.

Example: Gitleaks detects a secret.

```text
Gitleaks Scan
      |
      v
  Secret Found?
      |
     +---+---+
     |       |
    Yes      No
     |       |
    Fail    Pass
  Pipeline Pipeline
```

Similarly, OWASP Dependency-Check and SonarQube may have Pipeline gates based on configured conditions.

### Scan vs Gate

| Scan                | Gate                                   |
|---------------------|----------------------------------------|
| Performs analysis   | Evaluates analysis results             |
| Identifies findings | Determines whether execution continues |
| Generates reports   | Passes or fails according to policy    |

**Scan = Identify problems.**

**Gate = Decide whether the Pipeline can continue.**

A scan does not automatically fail the Pipeline for every finding. Failure behavior depends on tool configuration and Jenkins Pipeline logic.

---

# 13. What is a Build Artifact?

A Build Artifact is an output produced by the build process that can be stored, distributed or used in subsequent stages.

For a Java Spring Boot application, common artifacts include:

- JAR files
- WAR files
- Docker images

### Example: Gradle Build

Suppose you execute:

```bash
./gradlew clean build
```

Gradle may produce:

```text
core-java
    |
    +---- build
            |
            +---- libs
                    |
                    +---- core-java-1.0.0.jar
```

The JAR file is a Build Artifact.

```text
Source Code
    |
    v
Gradle Build
    |
    v
JAR File
    |
    v
Build Artifact
```

The artifact can subsequently be used to create a Docker image or deployed directly.

---

# 14. What is Nexus?

Nexus Repository is a repository manager used to store and manage software artifacts and packages.

It can store:

- JAR files
- WAR files
- Maven artifacts
- npm packages
- Other supported package formats
- Docker images (when Docker repositories are configured)

### Why do we need Nexus?

Suppose Jenkins builds your Spring Boot application.

```text
Source Code
    |
    v
  Jenkins
    |
    v
Gradle Build
    |
    v
  JAR File
    |
    v
Nexus Repository
```

Instead of keeping the generated artifact only in Jenkins workspace, Jenkins can upload it to Nexus.

Other processes and teams can retrieve the artifact later.

### Nexus vs Jenkins

| Jenkins                                 | Nexus                            |
|-----------------------------------------|----------------------------------|
| Automates CI/CD                         | Stores and manages artifacts     |
| Executes build and deployment workflows | Provides artifact repositories   |
| Runs Pipeline stages                    | Hosts stored artifacts           |
| Produces artifacts through builds       | Stores and distributes artifacts |

- **Jenkins = Automation and execution.**
- **Nexus = Artifact storage and distribution.**

---

# 15. What is Docker in Jenkins CI/CD?

Docker is a platform used to build, package and run applications in containers.

In CI/CD, Jenkins can use Docker to package an application into a Docker image.

### Example

Suppose your Spring Boot application produces:

```text
core-java-1.0.0.jar
```

You can package it into a Docker image.

```text
Spring Boot Application
        |
        v
     Gradle Build
        |
        v
       JAR File
        |
        v
     Docker Build
        |
        v
     Docker Image
        |
        v
    Docker Container
```

### Docker Image vs Docker Container

| Docker Image                                          | Docker Container                  |
|-------------------------------------------------------|-----------------------------------|
| Package containing application and runtime components | Running instance of an image      |
| Used to create containers                             | Executes the packaged application |
| Immutable template in typical workflow                | Runtime instance                  |

### Jenkins Docker Workflow

```text
Jenkins Agent
     |
     v
Docker Build
     |
     v
Docker Image
     |
     v
Docker Image Scan
     |
     v
Docker Registry
     |
     v
Deployment
```

---

# 16. What is Trivy Image Scanning?

Trivy is a vulnerability scanning tool used to identify security issues in software artifacts, including container images.

It can scan Docker images for vulnerabilities in:

- Operating system packages
- Installed software packages
- Application dependencies, depending on configuration

### Example

Suppose Jenkins builds this image:

```text
core-java:1.0.0
```

Trivy scans the image and identifies potential vulnerabilities.

```text
Docker Build
     |
     v
core-java:1.0.0
     |
     v
   Trivy
     |
     v
  Image Scan
     |
     v
  Scan Report
```

### Why scan Docker Images?

Even if your Java application code is clean, the Docker image may contain vulnerable OS packages or application libraries.

```text
Docker Image
    |
    +---- Linux Base Image
    +---- OS Packages
    +---- Java Runtime
    +---- Application JAR
             |
             +---- Java Dependencies
```

A vulnerability may exist in any of these components.

**Trivy answers: Does the image contain components associated with known vulnerabilities?**

---

# 17. Jenkins CI/CD Pipeline for a Java Spring Boot Project

Consider a Java Spring Boot project using Gradle and Docker.

A typical Pipeline may look like this:

```text
Developer Pushes Code
        |
        v
      GitLab
        |
        v
      Jenkins
        |
        v
   Checkout Code
        |
        v
  Clean Workspace
        |
        v
  Gitleaks Scan
        |
        v
  Gitleaks Gate
        |
        v
  Gradle Build
        |
        v
  OWASP Dependency-Check
        |
        v
  Publish OWASP Report
        |
        v
  OWASP Gate
        |
        v
  SonarQube Analysis
        |
        v
  SonarQube Quality Gate
        |
        v
  Docker Build
        |
        v
  Trivy Image Scan
        |
        v
  Docker Image Push
        |
        v
  Nexus / Docker Registry
        |
        v
  Deployment
```

**This is an example workflow. The exact stage order, artifact handling and deployment process depend on project requirements.**

---

# 18. Example Jenkins Stage Names

Suppose you open a Jenkins Build for your `core-java` Job.

The stages could be:

```text
Build #5
   |
   +---- Tool Install
   +---- Clean Workspace
   +---- Checkout Code
   +---- Init Variables
   +---- Gitleaks Scan
   +---- Gitleaks Gate
   +---- Build
   +---- Resolve Artifact
   +---- OWASP Scan
   +---- Publish OWASP Results
   +---- OWASP Security Gate
   +---- SonarQube Analysis
   +---- SonarQube Quality Gate
   +---- Docker Build
   +---- Trivy Image Scan
   +---- Upload Artifact to Nexus
   +---- Deployment
```

### Understanding Each Stage

| Stage                    | Purpose                                      |
|--------------------------|----------------------------------------------|
| Tool Install             | Configures required Jenkins tools            |
| Clean Workspace          | Removes previous workspace files             |
| Checkout Code            | Retrieves source code from Git               |
| Init Variables           | Initializes Pipeline variables               |
| Gitleaks Scan            | Scans for exposed secrets                    |
| Gitleaks Gate            | Evaluates Gitleaks results                   |
| Build                    | Compiles, tests and packages application     |
| Resolve Artifact         | Locates generated artifact                   |
| OWASP Scan               | Scans dependencies for known vulnerabilities |
| Publish OWASP Results    | Publishes scan report                        |
| OWASP Security Gate      | Evaluates dependency scan findings           |
| SonarQube Analysis       | Analyzes source code                         |
| SonarQube Quality Gate   | Evaluates code quality conditions            |
| Docker Build             | Builds Docker image                          |
| Trivy Image Scan         | Scans Docker image for vulnerabilities       |
| Upload Artifact to Nexus | Uploads configured artifacts                 |
| Deployment               | Deploys application to target environment    |

---

# 19. Final Jenkins Mental Model

```text
             Jenkins Controller
                     |
                     | Manages Jobs, Pipelines,
                     | Scheduling and Builds
                     |
                     v
                Jenkins Job
                (core-java)
                     |
                     v
                  Build #5
                     |
                     v
             Pipeline (Jenkinsfile)
                     |
                     v
                Jenkins Agent
                     |
          +----------+-----------+
          |          |           |
          v          v           v
        Build     Security    Container
          |          |           |
        Gradle    Gitleaks    Docker Build
        Tests     OWASP       Trivy
        JAR       SonarQube
          |
          v
      Distribution
          |
          +---- Nexus
          |
          +---- Docker Registry
```

## Remember These Definitions

| Concept                | Meaning                                      |
|------------------------|----------------------------------------------|
| Jenkins                | Automation server                            |
| Controller             | Manages Jenkins and coordinates execution    |
| Agent                  | Executes Pipeline tasks                      |
| Folder                 | Organizes Jenkins Jobs                       |
| Job                    | Executable unit configured in Jenkins        |
| Pipeline               | CI/CD workflow                               |
| Jenkinsfile            | File containing Pipeline definition          |
| Build                  | One execution of a Job                       |
| Stage                  | Logical phase of a Pipeline                  |
| Step                   | Individual action inside a Stage             |
| Declarative Pipeline   | Structured Pipeline syntax                   |
| Scripted Pipeline      | Flexible Groovy-based Pipeline syntax        |
| `agent`                | Declarative execution placement              |
| `node`                 | Scripted node/workspace allocation           |
| Gitleaks               | Secret scanning                              |
| OWASP Dependency-Check | Dependency vulnerability scanning            |
| SonarQube              | Code quality and security analysis           |
| Security Gate          | Decision based on configured security checks |
| Docker                 | Container packaging and runtime platform     |
| Trivy                  | Container vulnerability scanning             |
| Nexus                  | Artifact and package repository manager      |

---

**The complete picture: Jenkins orchestrates the CI/CD workflow, Agents execute it, security tools validate it, artifacts are stored in repositories, and deployment processes deliver the application to its target environment.**