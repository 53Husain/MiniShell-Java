# MiniShell-Java

A custom Linux-like terminal built using Java that simulates core shell functionalities such as command execution, pipes, output redirection, background jobs, and Trie-based autocomplete.

## Features

### Core Shell Features

* Execute external system commands
* Built-in shell commands
* Current working directory support
* Command history management

### Built-in Commands

* `cd`
* `pwd`
* `clear`
* `cls`
* `history`
* `help`
* `mkdir`
* `touch`
* `echo`
* `jobs`
* `suggest`
* `exit`

### Advanced Features

* Pipe execution using `|`
* Output redirection using `>`
* Background process execution using `&`
* Background job tracking
* Trie-based autocomplete system
* Multithreaded process handling
* Custom command parser

---

# Technologies Used

* Java 17
* Maven
* ProcessBuilder API
* Multithreading
* Java Collections Framework
* File Handling
* Trie Data Structure

---

# Project Structure

```text
MiniShell/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── minishell/
│                   ├── autocomplete/
│                   ├── executor/
│                   ├── jobs/
│                   ├── parser/
│                   ├── redirect/
│                   ├── Shell.java
│                   └── Main.java
│
├── logs/
├── history/
├── scripts/
├── docs/
├── pom.xml
└── README.md
```

---

# How to Run

## Clone Repository

```bash
git clone https://github.com/53Husain/MiniShell-Java.git
```

## Open Project

Open the project in VS Code or IntelliJ IDEA.

---

# Compile Project

```bash
mvn clean compile
```

---

# Run Project

```bash
mvn exec:java
```

---

# Example Commands

## Normal Command

```bash
dir
```

## Pipe Execution

```bash
dir | findstr txt
```

## Output Redirection

```bash
dir > out.txt
```

## Background Process

```bash
ping google.com &
```

## Show Background Jobs

```bash
jobs
```

## Autocomplete Suggestions

```bash
suggest ec
```

---

# Concepts Implemented

* Operating System Concepts
* Process Management
* Inter Process Communication
* Multithreading
* Command Parsing
* Trie Data Structure
* DFS Traversal
* File Handling
* Shell Architecture Design

---

# Future Enhancements

* JavaFX GUI Terminal
* Linux Command Compatibility
* Shell Scripting Support
* Environment Variables
* TAB Autocomplete
* Multi-pipe Support
* Command Aliases
* Network Utilities
* Task Scheduler

---

# Author

Developed by Husain Lalji using Java and Maven.

---
