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

## 4. What Are CPU Registers?

Registers are very small and extremely fast storage locations inside the CPU.

They temporarily hold values that the CPU needs while executing instructions.

For example:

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

These register names are illustrative.

Actual register usage depends on the CPU architecture and compiler.

### Are Registers Per Thread?

Physical registers belong to the CPU core.

They are not permanently allocated to individual threads.

However, each thread has its own logical execution context, which includes the register values required to resume its execution.

The OS saves and restores this state during context switching.

---

## 5. What Is Context Switching?

Context switching happens when the OS stops executing one thread and starts executing another thread on the CPU.

Let's assume:

- One CPU core
- Two threads (T1 and T2)

### Step 1: Thread 1 Gets the CPU

Thread 1 start executing.

```text
CPU CORE
-------------------------
Running Thread 1

R1 = 10
R2 = 20
PC = Instruction 5
-------------------------

Thread 2 = Waiting
```

### Step 2: OS Saves Thread 1's Context

Suppose Thread 1's time slice expires.

The OS saves the necessary execution state of Thread 1.

```text
Thread 1 Saved Context:

R1 = 10
R2 = 20
PC = Instruction 5
```

Thread 1's stack and local variables remain preserved.

### Step 3: Thread 2 Gets the CPU

The OS restores Thread 2's previously saved execution context into the CPU.

```text
CPU CORE
-------------------------
Running Thread 2

R1 = 50
R2 = 60
PC = Instruction 3
-------------------------

Thread 1 = Paused
```

Now Thread 2 continues from its previous execution position.

### Step 4: Thread 1 Gets the CPU Again

When the OS switches back to Thread 1:

1. Save Thread 2's current execution context.
2. Restore Thread 1's saved execution context.
3. Thread 1 resumes from its previous execution position.

### Context Switching Flow

```text
       Thread 1 Running
              | (time slice expires)
              v
     Save Thread 1 Context
              |
              v
     Restore Thread 2 Context
              |
              v
       Thread 2 Running
              |
              v
     Save Thread 2 Context
              |
              v
     Restore Thread 1 Context
              |
              v
       Thread 1 Running
```

**Important:**

- Thread 1's stack is not destroyed.
- Thread 1's local variables are not destroyed.
- Its execution state is preserved.
- Only its CPU execution is paused.

---