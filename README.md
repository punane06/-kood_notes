# Notes CLI Tool

A robust, interactive **Command-Line Interface (CLI)** tool implemented in Java for managing short, single-line notes organized into persistent, user-defined collections.

This project demonstrates programming fundamentals, effective data persistence, and comprehensive input validation, making the application reliable and maintainable.

## 👥 Contributors

- Ragnar Raig _(Team Leader)_
- Kadi Kerner
- Ergo Tammel

## 🚀 Getting Started

The following steps cover how to obtain the project and prepare the environment.

### 1. Clone the Repository

To get a local copy of this project for development, testing, or code review:

```bash
# Use the actual command provided by your version control system
$> git clone https://gitea.kood.tech/ragnarraig/notes
$> cd notes
```

### 2. Installation Prerequisites

To successfully compile and run the Notes CLI Tool, the following must be installed:

- **Java Development Kit (JDK)** version 8 or newer.
- A functional command-line environment (Terminal, Command Prompt, PowerShell).

## 💻 Usage

The application requires exactly one command-line argument, which specifies the name of the note collection to manage.

### Compiling the application

To successfully compile the code use the command in the project root (run from the `notes` folder):

```bash
javac -d build -sourcepath src src/notes/app/*.java
```

### Running the Application

After compiling the code, execute the program as follows:

```bash
# Example 1: Starting the tool for a new or existing collection named 'demonotes'
$> java -cp build notes.app.Notes demonotes

# Example 2: Displaying the help message
$> java -cp build notes.app.Notes --help
```

Notes:

- The commands above work on Unix-like shells (bash) and on Windows (Command Prompt or PowerShell) when run from the project root directory. There is no additional classpath separator needed for this simple run (only the `build` folder).
- If you prefer an IDE (IntelliJ, Eclipse), import the project as a Java project and run the `notes.app.Notes` main class.

### CLI Arguments and Help Message

If the program is run without arguments, with an incorrect number of arguments, or with the help flags, the standard usage instructions are displayed:

```bash
Usage: java -cp build notes.app.Notes [COLLECTION]

This tool allows users to manage short single-line notes within a collection.

Options:
-h, --help       Show this help message and exit
[COLLECTION]     The name of the collection to manage
```

If more than one argument is passed to the program, it guides you to the help page

```bash
java -cp build notes.app.Notes DemoNotes DemoNotes2

# Output:

Please select 1 Collection to edit
This must be a single string!

Tip: try -h for more info

```

## 💡 Interactive Example Session

Below is a demonstration of the tool's core functionality using the collection `packing_list`:

```bash
$> java -cp build notes.app.Notes packing_list
Welcome to the notes tool!

Collection: Packing List

Select operation:

1. Show notes
2. Add a note
3. Delete a note
4. Exit
$> 1

Notes:
001 - delorean
002 - flux capacitor
003 - brain-wave analyzer helmet
004 - OUTATIME license plate

---

Select operation:
...
$> 2

Enter the note:
$> self-lacing shoes

"self-lacing shoes" added to Packing List

---

Select operation:
...
$> 3

Enter the number of the note to remove or 0 to cancel:
...
$> 003

"brain-wave analyzer helmet" deleted from Packing List

---

Select operation:
...
$> 4

Bye!
```
