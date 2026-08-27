# MiniLang+ Compiler Project

## Overview
This project implements a lexical analyzer and parser for the MiniLang+ programming language using ANTLR. The project follows the original specification and includes an extension to support string and character literals.

The project supports:
- Variable assignment
- If / Else statements
- While loops
- For loops
- Print statements
- Arithmetic expressions
- Boolean expressions
- String literals
- Character literals

---

## Project Files

- MiniLangLexer.g4 → lexical rules
- MiniLangParser.g4 → parser grammar
- valid1.txt → valid test case 1
- valid2.txt → valid test case 2
- invalid1.txt → invalid test case 1
- invalid2.txt → invalid test case 2
- parse_tree_output.txt → parse tree results
- Report.pdf → project report

---

## Requirements

- Java 20 or later
- ANTLR 4.13.2

---

## How to Run

###  Add the ANTLR library to the classpath (External JAR)

### Go to the project src path on CMD

### Generate lexer and parser files

```bash
java -jar D:\antlr-4.13.2-complete.jar MiniLangLexer.g4 MiniLangParser.g4
```

### Compile generated files

```bash
javac -cp ".;D:\antlr-4.13.2-complete.jar" *.java
```

# Run Main.java in Eclipse to execute the test files and display the parse tree.

---

## Notes

The project focuses only on lexical and syntax analysis.

No semantic analysis is implemented.

String and character literal support were added as an extension to the original MiniLang+ specification.

---

## Authors

Mohammed Al Bassam,
Nawaf Al Beshr
