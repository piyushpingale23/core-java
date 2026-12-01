# How Java Code Reaches the CPU and How CPU Registers Work

## 1. Overview

When we execute a Java program, the JVM process starts and loads the required classes.

The JVM executes Java bytecode using two approaches:

1. Interpreter
2. JIT (Just-In-Time) Compiler

The CPU cannot directly understand Java source code or JVM bytecode. It understands native machine instructions.

Therefore, Java code must go through the JVM execution process before the CPU can execute the corresponding operations.

---

## 2. How Does Java Code Reach the CPU?

Let's understand with an example.

```java
public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println(sum);
    }
}
```

### Step 1: Java Compiler Generates Bytecode

When we compile the Java program:

```bash
javac Main.java
```

The Java compiler generates:

```text
Main.class
```

This `.class` file contains JVM bytecode.

Important:

- Java source code is converted into bytecode.
- Bytecode is not machine code.
- CPU cannot directly execute JVM bytecode.

### Step 2: JVM Loads the Class

When we execute:

```bash
java Main
```

The JVM process starts.

The ClassLoader loads the required `.class` files and makes class information available to the JVM.

Now the JVM can execute the bytecode.

### Step 3: JVM Executes Bytecode

The JVM uses two major execution approaches.

**1. Interpreter**

- Reads bytecode instructions.
- Executes them by performing the corresponding operations.
- The interpreter itself is native code running on the CPU.

**2. JIT Compiler**

- Identifies frequently executed code.
- Compiles that code into native machine instructions.
- Stores generated machine code in the JVM code cache.
- Allows the CPU to execute the generated machine instructions directly.

### Overall Flow

```text
Java Source Code (.java)
          |
          v
    Java Compiler
       (javac)
          |
          v
    Bytecode (.class)
          |
          v
         JVM
          |
          +--------------------+
          |                    |
          v                    v
     Interpreter          JIT Compiler
          |                    |
          |                    v
          |              Machine Code
          |                    |
          +---------+----------+
                    |
                    v
                   CPU
                    |
                    v
                Execution
```

---

## 3. How Does Machine Code Reach the CPU?

Let's assume the JIT compiler has compiled a frequently executed Java method.

The generated machine code is stored in JVM-managed executable memory, commonly called the JIT Code Cache.

Now the CPU needs to execute those instructions.

### Execution Process

1. JVM transfers control to the compiled method.
2. CPU fetches machine instructions from memory.
3. CPU decodes the instructions.
4. CPU executes the instructions.
5. Results are stored in registers or memory as required.

```text
       JVM Memory
      (JIT Code Cache)
             |
             | Machine Instructions
             v
        CPU Fetch Unit
             |
             v
        Decode Unit
             |
             v
       Execution Unit
             |
             v
          Result
```

**Important:**

The CPU does not need the entire program to be copied into the CPU.

It fetches instructions from memory as needed.

CPU caches (L1, L2 and L3) help provide faster access to frequently used instructions and data.

---


## 4. CPU Registers and Context Switching

### 4.1 What Are CPU Registers?

CPU registers are very small and extremely fast storage locations inside the CPU.

- They temporarily hold values required by the CPU.
- The CPU uses registers while performing calculations and executing instructions.
- They are much faster to access than RAM.

Think of registers as a small working space inside the CPU.

### Example

Suppose we have:

```java
int a = 10;
int b = 20;

int c = a + b;
```

Conceptually, the CPU may perform the following operations:

```text
R1 = 10
R2 = 20

CPU Operation:

R3 = R1 + R2

Result:

R3 = 30
```

Here:

- R1 stores the first value.
- R2 stores the second value.
- R3 stores the result.

Note:
- R1, R2 and R3 are illustrative register names.
- Actual register usage depends on CPU architecture and compiler.
- CPU registers can also hold addresses and other execution-related information.

---

### 4.2 What Is JVM PC Register?

Every Java thread has its own JVM PC (Program Counter) register.

It tracks the current bytecode instruction being executed by that thread.

### Example

Suppose we have:

```java
public void calculate() {
    int a = 10;
    int b = 20;
    int c = a + b;
}
```

Conceptually, the JVM executes bytecode instructions.

```text
Bytecode Instructions:

Instruction 0: Store 10 into a
Instruction 1: Store 20 into b
Instruction 2: Add a and b
Instruction 3: Store result into c
```

The JVM PC register tracks the current bytecode instruction.

For example:

```text
JVM PC Register = Instruction 2
```

This means the thread is currently at the second instruction in this illustrative sequence.

### Important Points

- Every Java thread has its own JVM PC register.
- It tracks bytecode execution position.
- It does not convert bytecode into native machine instructions.
- The JVM Interpreter executes bytecode.
- The JIT compiler can compile frequently executed bytecode into native machine code.

### Java Execution Flow

```text
Java Source Code
       |
       v
Java Compiler (javac)
       |
       v
Java Bytecode (.class)
       |
       v
JVM Interpreter / JIT Compiler
       |
       v
Native Machine Instructions
       |
       v
CPU Executes Instructions
```

Note:

When executing native methods, the JVM PC register's value is undefined according to the JVM specification.

---

### 4.3 Difference Between JVM PC Register and CPU Registers

These are two different concepts.

| JVM PC Register | CPU Registers |
|---|---|
| Part of JVM execution model | Physical hardware inside CPU |
| Each Java thread has its own | Not permanently assigned to threads |
| Tracks current bytecode instruction | Temporarily holds values and execution state |
| Maintained by JVM | Used by CPU during execution |

### Remember

- JVM PC Register tracks where a Java thread is in bytecode execution.
- JVM Interpreter / JIT handles bytecode execution and compilation.
- CPU registers hold values and state needed during native instruction execution.

---

### 4.4 Are CPU Registers Per Thread?

No. Physical registers belong to the CPU core.

They are not permanently allocated to individual threads.

However, each thread has its own logical execution context, which includes the CPU register values required to resume its execution.

The OS saves and restores the necessary CPU execution state during context switching.

### Example

Suppose we have:

- One CPU core.One CPU core.
- Two threads (T1 and T2).

Both threads need to use the same CPU core.

```text
CPU Core
-------------------------
Physical CPU Registers
-------------------------

Currently executing T1
```

When T1 stops executing and T2 gets the CPU, the CPU registers are used for T2's execution.

The OS preserves the necessary execution state of T1, so it can resume later.

---

### 4.5 What Is Context Switching?

Context switching happens when the OS stops executing one thread and starts executing another thread on the CPU.

Let's assume:

- One CPU core.
- Two threads (T1 and T2).

### Step 1: Thread 1 Gets the CPU

Thread 1 start executing.

```text
CPU CORE
-------------------------
Running Thread 1

CPU Registers:
R1 = 10
R2 = 20

JVM PC:
Instruction 5
-------------------------

Thread 2 = Waiting
```

Here:
- R1 and R2 represent temporary CPU register values.
- JVM PC represents Thread 1's current bytecode position.

Note: This is a simplified conceptual representation. JVM PC and physical CPU registers are different things.

### Step 2: OS Saves Thread 1's Context

Suppose Thread 1's time slice expires.

The OS saves the necessary CPU execution state of Thread 1.

```text
Thread 1 Saved Context:

CPU Register State:
R1 = 10
R2 = 20

Execution Position:
Preserved

JVM PC:
Maintained by JVM
```

Thread 1's JVM stack and local variables remain preserved.

### Step 3: Thread 2 Gets the CPU

The OS restores Thread 2's previously saved CPU execution state.

```text
CPU CORE
-------------------------
Running Thread 2

CPU Registers:
R1 = 50
R2 = 60

Thread 2 Execution State:
Restored
-------------------------

Thread 1 = Paused
```

Now Thread 2 continues from its previous execution position.

### Step 4: Thread 1 Gets the CPU Again

When the OS switches back to Thread 1:

1. Save Thread 2's current CPU execution state.
2. Restore Thread 1's saved CPU execution state.
3. Thread 1 continues its execution.

The JVM also maintains Thread 1's own execution context, including its JVM PC and stack.

---

## 6. Context Switching Flow

```text
       Thread 1 Running
              |
              | Time slice expires
              v
     Save Thread 1 CPU State
              |
              v
     Restore Thread 2 CPU State
              |
              v
       Thread 2 Running
              |
              v
     Save Thread 2 CPU State
              |
              v
     Restore Thread 1 CPU State
              |
              v
       Thread 1 Running
```

---

## 7. Important Points to Remember

1. CPU registers are very small and fast storage locations inside the CPU.
2. CPU registers temporarily hold values required during instruction execution.
3. Physical CPU registers belong to CPU cores, not permanently to individual threads.
4. Every Java thread has its own JVM PC register.
5. JVM PC tracks the current bytecode instruction of the thread.
6. JVM Interpreter / JIT handles bytecode execution and native code compilation.
7. OS saves and restores the necessary CPU execution state during context switching.
8. Each thread maintains its own JVM stack, local variables and execution context.
9. Context switching allows multiple threads to share CPU execution time.

### Easy Way to Remember

Think of CPU registers as a shared working desk.

- Different threads use the same desk.
- When one thread stops executing, its necessary CPU state is saved.
- Another thread can use the CPU.
- When the first thread resumes, its saved execution state is restored.

This is how threads maintain their individual execution state even when sharing the same CPU core.
