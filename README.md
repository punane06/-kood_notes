# NOTES

Program consists of:

Main.java

    NotesCLI.java
    //Break down the project into manageable tasks, such as implementing the CLI first before moving on to file handling.


    FileHandling.java
    //Create a functionality to manage text files for each collection. This should include logic to check if a file exists, load existing notes, and create a new file if it doesn't.

    ...Edit/add as you wish.

















--------
Program should be continuously running until exited by the user.
It should accept exactly one argument: [COLLECTION]
Display Usage if no argument, incorrect number of arguments, or -h/--help is provided:
```
$> java Notes.java --help
Usage: java Notes.java [COLLECTION]

This tool allows users to manage short single-line notes within a collection.

Options:
-h, --help       Show this help message and exit
[COLLECTION]     The name of the collection to manage
```
## Database Management *
* Create separate text file for each collection (if it doesn't exist)
* Load existing file if collection exists
* Persist notes and collections between runs of the tool

## Error handling
* Implement input validation for commands and note entries
* Provide clear error messages, gracefully recovering without crashing

## Documentation
* Create a README.md that includes:

* Project overview and key features
* Installation prerequisites
* Usage and example commands
* Contributors
