# Java Fundamentals: A Beginner's Course

Welcome! This single guide takes you from "What is Java?" to the core ideas used in everyday Java development. Read it from top to bottom. It covers background and setup first, then explains the language concepts in a learning-friendly order.

The short code fragments illustrate individual ideas; they are not complete programs. Runnable examples are in [`01-Basics`](../01-Basics/).

## Contents

1. [What is Java?](#1-what-is-java)
2. [A short history of Java](#2-a-short-history-of-java)
3. [How the Java platform works](#3-how-the-java-platform-works)
4. [Install Java on Windows](#4-install-java-on-windows)
5. [Core Java concepts](#5-core-java-concepts)
6. [Errors and debugging](#6-errors-and-debugging)
7. [Good habits and what to learn next](#7-good-habits-and-what-to-learn-next)
8. [Check your understanding](#8-check-your-understanding)

## 1. What is Java?

Java is a general-purpose programming language and a software platform. People use it to create backend services, business applications, developer tools, and many other kinds of software.

Think of a programming language as a way to give precise instructions to a computer. Java is designed so that developers can write those instructions in a structured way, and the Java tools can check many mistakes before the software runs.

### Why Java is popular

- **Portable:** Java code is compiled to bytecode that can run on different systems with a compatible Java Virtual Machine (JVM).
- **Statically typed:** Each value has a type, and the compiler checks many type-related mistakes.
- **Well-equipped:** Java includes a large standard library and has a mature ecosystem of tools and frameworks.
- **Automatic memory management:** The runtime can reclaim memory that an application no longer needs.
- **Widely used:** Java is common in server-side software, enterprise applications, education, and development tooling.

Portability is not automatic in every situation: software can still depend on a particular operating system, device, or external library.

**Java is not JavaScript.** They are separate languages with different histories, runtimes, and typical uses.

## 2. A short history of Java

| Year | Milestone |
| --- | --- |
| 1991 | Sun Microsystems began the Green Project for software used in networked consumer devices. James Gosling led the team. The language was first called Oak. |
| 1995 | The language was renamed Java and publicly introduced as the World Wide Web was growing. |
| 1996 | JDK 1.0 was released, making Java's development tools and runtime broadly available. |
| 1998 | Java 2 introduced platform editions, including Java 2 Standard Edition (J2SE). |
| 2006-2007 | Sun began releasing much of the Java platform as open-source software through OpenJDK. |
| 2010 | Oracle completed its acquisition of Sun Microsystems and took stewardship of Java. |
| 2014 | Java 8 added major features including lambda expressions and the Streams API. |
| 2017 | Java 9 introduced the module system. The six-month feature-release cadence began around this period. |
| 2018 | Java 11 became a Long-Term Support (LTS) release. |
| 2021 | Java 17 became an LTS release. |
| 2023 | Java 21 became an LTS release. |
| 2025 | Java 25 became an LTS release. |

Java has regular feature releases and LTS releases. LTS means a vendor offers a longer support period for that release, but support dates and terms differ by vendor. Beginners should generally choose an LTS version unless a class or project requires another version.

For current release details, see [OpenJDK](https://openjdk.org/) and the [Oracle Java SE support roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html).

## 3. How the Java platform works

### The journey from code to running application

```text
Java source (.java) -> compiler (javac) -> bytecode (.class) -> JVM -> application runs
```

1. A developer writes human-readable Java source code.
2. The Java compiler checks it and translates it into bytecode.
3. The JVM loads and executes that bytecode on the current system.

This is why the same Java application can often run on different operating systems. The target system needs a compatible JVM, and the application must not rely on incompatible platform-specific components.

### JDK, JRE, and JVM

These names refer to related but different things:

- **JDK (Java Development Kit):** The package to install when learning or developing Java. It includes the compiler and other development tools, as well as runtime components.
- **JRE (Java Runtime Environment):** A term for the JVM and libraries needed to run Java applications. It is useful to know, but a separate JRE installer is not always offered.
- **JVM (Java Virtual Machine):** The runtime engine that loads and executes Java bytecode.

For development, install a **JDK**. You do not need to search for a separate JRE.

Common JDK tools include:

| Tool | Purpose |
| --- | --- |
| `javac` | Compiles Java source files. |
| `java` | Starts a Java application. |
| `jshell` | Lets you try Java expressions interactively. |
| `javadoc` | Creates API documentation from source comments. |

### OpenJDK and JDK vendors

**OpenJDK** is the open-source project for developing the Java platform. Vendors publish JDK distributions with their own installers, update processes, support policies, and licensing terms. Examples include Eclipse Temurin and Oracle JDK. Choose a trusted vendor and review its terms.

### Java platform editions

- **Java SE (Standard Edition)** provides the core Java language, JVM, and standard APIs. It is the right place to start.
- **Jakarta EE** provides specifications for enterprise application services built on Java. It was formerly known as Java EE and is usually studied after core Java.
- **Java ME (Micro Edition)** was designed for constrained and embedded devices. It is not normally needed for a beginner's desktop setup.

### Important vocabulary

| Term | Simple meaning |
| --- | --- |
| **Source code** | Human-readable instructions written by a programmer. |
| **Compiler** | A tool that checks source code and translates it into bytecode. |
| **Bytecode** | The `.class` instructions that the JVM can run. |
| **Runtime** | The software environment that runs an application. |
| **API** | A set of ready-made classes and methods that other code can use. |

## 4. Install Java on Windows

This project uses Java examples that can run from PowerShell. Install a JDK, not just a runtime.

### Step 1: Choose a JDK

Unless your course or project specifies a version, choose an LTS JDK offered by a trusted vendor. Java 25 is an LTS release; check the vendor page for current downloads and support terms.

- [Eclipse Temurin downloads](https://adoptium.net/temurin/releases/) - choose a Windows JDK package.
- [Oracle Java downloads](https://www.oracle.com/java/technologies/downloads/) - review Oracle's terms for the selected version and use.

For a typical Windows computer, choose **JDK**, **Windows**, and the correct architecture (usually **x64**). The Temurin MSI installer is a straightforward option.

### Step 2: Install the JDK

1. Download the installer from the vendor's official website.
2. Run the installer and follow its instructions.
3. If offered, enable the options to add Java to `PATH` and configure `JAVA_HOME`.
4. Finish the installation.
5. Close and reopen PowerShell so it picks up the environment changes.

`JAVA_HOME` should point to the JDK installation folder, not its `bin` folder. `PATH` should include the JDK's `bin` folder so Windows can find `java` and `javac`. If the installer configured these, do not add duplicate entries manually.

### Step 3: Verify the installation

Open a **new** PowerShell window and run:

```powershell
java -version
javac -version
$env:JAVA_HOME
where.exe java
where.exe javac
```

Both `java -version` and `javac -version` should print version information. `where.exe` shows which executable Windows finds. `JAVA_HOME` may be blank if you did not configure it; some development tools use it, but the basic Java commands can work without it.

### Step 4: Choose an editor (optional)

The JDK is required; an IDE is optional. You can start with a text editor and PowerShell, or use:

- [Visual Studio Code](https://code.visualstudio.com/) with Microsoft's **Extension Pack for Java**
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) with Java support

An IDE does not replace the JDK. Configure it to use the JDK you installed.

### Troubleshooting installation

**`java` or `javac` is not recognized**

- Confirm that you installed a JDK, not just a runtime.
- Open a new PowerShell window.
- Check that the JDK's `bin` folder is on `PATH`.
- Run `where.exe java` and `where.exe javac` to see which installations Windows finds.

**`java` works but `javac` does not**

Windows may be finding a runtime-only installation or a different Java installation first. Install a JDK and make sure its `bin` folder appears before older Java entries in `PATH`.

**The version is not the one you expected**

You may have multiple JDKs installed. Use `where.exe java` and `where.exe javac` to inspect the selected executables. Adjust `PATH` or your IDE's configured JDK if needed.

**`JAVA_HOME` is missing**

Some installers do not set it automatically. If a tool requires it, use Windows **Environment Variables** settings to set `JAVA_HOME` to the JDK installation folder, then add `%JAVA_HOME%\bin` to `PATH`. Open a new terminal afterward.

## 5. Core Java concepts

Think of a program as instructions working with information:

1. **Data** is information, such as a name, price, or item count.
2. **Operations** calculate or compare data.
3. **Control flow** chooses which instructions run and how often.
4. **Methods** give names to reusable actions.
5. **Objects** bring related data and behavior together.
6. **Libraries** provide useful building blocks.

Java's rules help make these instructions precise. The following snippets are short illustrations, not complete programs.

### 5.1 Java's basic vocabulary

| Term | Simple meaning |
| --- | --- |
| **Keyword** | A reserved word with a meaning in Java, such as `class`, `if`, or `return`. |
| **Identifier** | A programmer-chosen name, such as `totalPrice`. |
| **Variable** | A named place to hold a value. |
| **Literal** | A value written directly in code, such as `42` or `"hello"`. |
| **Expression** | Code that produces a value, such as `price * quantity`. |
| **Statement** | An instruction, commonly ending with a semicolon. |
| **Block** | A group of statements enclosed in braces `{ }`. |
| **Method** | A named group of instructions that can be called. |
| **Class** | A description of a kind of object and its behavior. |
| **Object** | A specific instance of a class, with its own data and behavior. |

Java is **case-sensitive**: `score`, `Score`, and `SCORE` are different names. Most statements end with `;`. Braces mark the start and end of classes, methods, and control-flow blocks.

### 5.2 Variables and data types

A variable has a type, a name, and a value:

```java
int itemCount = 4;
```

Read this as: “Create an integer variable called `itemCount` and give it the value `4`.”

Java's eight primitive types are:

| Type | Use it for | Example |
| --- | --- | --- |
| `byte` | Small whole numbers | `byte retryCount = 3;` |
| `short` | Small-to-medium whole numbers | `short roomNumber = 120;` |
| `int` | Most whole-number calculations | `int score = 95;` |
| `long` | Very large whole numbers | `long population = 8_000_000_000L;` |
| `float` | Decimal values with less precision | `float progress = 0.5F;` |
| `double` | Most decimal calculations | `double price = 19.99;` |
| `char` | One character | `char grade = 'A';` |
| `boolean` | A true-or-false value | `boolean isOpen = true;` |

Use `int` and `double` for most beginner exercises. The `L` and `F` suffixes mark `long` and `float` number literals.

`String` stores text and is a reference type rather than a primitive:

```java
String name = "Mina";
```

Strings are **immutable**: an operation that appears to change a string creates a new string instead. Compare string contents with `.equals(...)`:

```java
name.equals("Mina")
```

For primitive values, `==` compares values. For object references, `==` checks whether they refer to the same object; it does not generally compare object contents.

Use `final` when a variable must not be reassigned:

```java
final int MAX_ATTEMPTS = 3;
```

Local variables must receive a value before they are read. Use meaningful names such as `monthlyTotal` instead of `mt`.

### 5.3 Type conversion

Java can automatically widen a value to a compatible larger type:

```java
int count = 7;
double preciseCount = count;
```

Narrowing requires an explicit cast and may lose information:

```java
double price = 19.99;
int wholePrice = (int) price; // The fractional part is discarded.
```

Text can be converted to an integer with `Integer.parseInt("25")`. The text must contain a valid integer; invalid input can cause an exception.

### 5.4 Operators and expressions

| Purpose | Operators | What they do |
| --- | --- | --- |
| Arithmetic | `+`, `-`, `*`, `/`, `%` | Calculate or find a remainder. |
| Comparison | `==`, `!=`, `<`, `<=`, `>`, `>=` | Compare values. |
| Logical | `&&`, `||`, `!` | Combine or reverse true/false conditions. |
| Assignment | `=`, `+=`, `-=`, `*=`, `/=` | Store or update values. |
| Increment/decrement | `++`, `--` | Increase or decrease by one. |

If both operands of `7 / 2` are integers, Java returns `3` because integer division drops the fractional part. `7.0 / 2` returns `3.5`.

`&&` means “and”; `||` means “or.” Java uses **short-circuit evaluation**: it stops checking once the result is already known. Use parentheses when they make the order of a calculation clearer.

### 5.5 Control flow: decisions and repetition

Normally, Java runs instructions from top to bottom. Control-flow statements change that order.

Use `if` when a block should run only if a condition is true:

```java
if (temperature > 30) {
    // Runs when the condition is true.
} else {
    // Runs otherwise.
}
```

Use `else if` for additional conditions. Use `switch` when comparing one value with several cases.

For repetition:

- Use `for` when the number of repetitions is known or count-based.
- Use `while` when repetition should continue until a condition changes.
- Use enhanced `for` to visit each item in an array or collection.

Every loop needs a way to finish. If its condition never becomes false and there is no exit, it can run forever.

### 5.6 Methods: reusable actions

A method is a named action. It can receive input through **parameters** and return a result:

```java
static int add(int first, int second) {
    return first + second;
}
```

Here, `first` and `second` are parameters, `int` is the result type, and `return` provides the result. A `void` method performs an action but does not return a value.

Methods help avoid repeated logic, give tasks meaningful names, and break large problems into smaller pieces. Keep each method focused. Methods can share a name when their parameter lists differ; this is called **overloading**. Changing only a method's return type is not enough to overload it.

### 5.7 Arrays, strings, and collections

An **array** stores a fixed number of values of one type. Its first index is `0`. An array containing four values has indexes `0`, `1`, `2`, and `3`.

Collections are flexible containers for groups of objects:

- `List` keeps items in order and allows duplicates.
- `Set` keeps unique items.
- `Map` stores values by key, like a dictionary.

**Generics** describe what a collection contains:

```java
List<String> names;
```

This says that `names` is a list of strings. The collections topic later in the repository explores these types in code.

### 5.8 Object-oriented programming

A **class** is a description; an **object** is an actual instance created from that description. A `BankAccount` class might define a balance and actions such as depositing money. Each account object has its own balance.

Four central object-oriented ideas are:

1. **Encapsulation:** protect an object's data and provide clear methods for using it.
2. **Inheritance:** define a class based on another when there is a genuine “is a” relationship.
3. **Polymorphism:** use a common parent type or interface while allowing each implementation to behave differently.
4. **Abstraction:** expose what a caller needs and hide unnecessary implementation details.

Prefer simple designs. Inheritance is not needed for every relationship; composition (“has a”) is often clearer.

### 5.9 Exceptions: handling problems

An exception represents an unusual condition that interrupts normal execution, such as converting invalid text to a number or trying to open a missing file.

Use `try` and `catch` for an expected problem you can handle:

```java
try {
    // Code that may fail.
} catch (NumberFormatException exception) {
    // Respond to text that is not a valid number.
}
```

Catch exceptions meaningfully. Avoid catching everything and silently ignoring it, because that hides failures.

### 5.10 Packages and the standard library

The **standard library** is a set of ready-made Java classes. **Packages** organize those classes. An `import` statement lets source code use a class by its short name.

For example, `Scanner` belongs to the `java.util` package. You do not need to memorize every package; learn to look up documentation when you need a class.

### 5.11 A simple memory model

As a beginner's mental model, primitive variables hold simple values, while reference variables identify objects. Method calls have their own local variables, and objects are managed by the JVM. The **garbage collector** can reclaim objects that are no longer reachable by the program.

This is a model to help reason about code, not a complete description of every JVM implementation. In ordinary Java programs, you normally do not manually free memory.

## 6. Errors and debugging

| Error kind | When it appears | Example |
| --- | --- | --- |
| **Compile-time error** | Before the program starts | Missing semicolon or using an incompatible type. |
| **Runtime error** | While the program is running | Dividing by zero with integers or using an invalid array index. |
| **Logic error** | The program runs but gives the wrong answer | Adding values where the calculation requires multiplication. |

When an error appears:

1. Read the first useful compiler or runtime message.
2. Note the file and line it identifies.
3. Check the code around that location.
4. Fix one issue, run again, and repeat.

Common beginner mistakes include comparing strings with `==`, forgetting that array indexes start at zero, expecting integer division to keep decimals, and writing a loop with no exit condition.

## 7. Good habits and what to learn next

- Use `UpperCamelCase` for classes: `BankAccount`.
- Use `lowerCamelCase` for variables and methods: `monthlyTotal`.
- Use uppercase with underscores for constants: `MAX_RETRIES`.
- Indent blocks consistently and choose names that explain a value's purpose.
- Keep methods focused and small enough to understand.
- Comment to explain a non-obvious reason, not to repeat what the code already says.
- You do not need to memorize every keyword or API. Focus on what problem each concept solves.

### Suggested study order

1. [`01-Basics`](../01-Basics/) - first runnable examples.
2. [`02-Control-Statements`](../02-Control-Statements/) - conditions and loops.
3. [`03-OOP-Concepts`](../03-OOP-Concepts/) - classes and object-oriented design.
4. Continue with arrays, collections, and exception handling.

Read a concept, explain it in your own words, then run a related example. Change one value at a time and predict what will happen before running it.

## 8. Check your understanding

Try to answer these without looking back:

1. What does the Java compiler produce, and what runs that result?
2. What is the difference between the JDK and JVM?
3. Why should string contents usually be compared with `.equals(...)`?
4. Why does `7 / 2` produce `3` when both values are integers?
5. When would you choose a `while` loop instead of a `for` loop?
6. What is the difference between a class and an object?
7. What is one difference between a `List` and a `Set`?
8. How is a compile-time error different from a logic error?

### Answers

1. The compiler produces bytecode in `.class` files; the JVM runs it.
2. The JDK is the development kit with tools such as `javac`; the JVM executes bytecode.
3. `.equals(...)` compares string contents; `==` checks whether references identify the same object.
4. Integer division discards the fractional part.
5. Use `while` when repetition depends on a condition rather than a known count.
6. A class describes a type; an object is an instance of that type.
7. A list is ordered and can contain duplicates; a set stores unique items.
8. A compile-time error prevents compilation; a logic error lets the program run but produce an incorrect result.

## Further reading

- [Dev.java learning material](https://dev.java/learn/)
- [OpenJDK](https://openjdk.org/)
- [Oracle Java SE support roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html)
- [Eclipse Temurin downloads](https://adoptium.net/temurin/releases/)
- [Oracle Java downloads](https://www.oracle.com/java/technologies/downloads/)
