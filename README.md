# Hierarchical File Explorer (Java)

A terminal-based file system simulator developed as part of the **CSC301: Data Structures and Algorithms** course at **Abu Dhabi University**. It models a hierarchical directory structure and supports interactive navigation and search.

## 🚀 Key Features
- **N-ary Tree Implementation**: Represents a hierarchical directory structure using a custom tree.
- **Dynamic Navigation**: Supports movement between parent and child directories.
- **Recursive Search**: Locates files and folders using recursive traversal.
- **Tree Visualization**: Displays the hierarchy with level-based indentation.
- **Extension-Based Search**: Locates files by extension using recursive traversal across the tree.

## 📋 Requirements
- **Java 22** (`javac` / `java`)

## 💻 How to Run (Terminal)

### Compile
From the project root (the folder that contains the `edu/` directory):

```bash
javac edu/csc301/fs/*.java
```

> If your project has additional subpackages, compile everything under `edu/` instead:
> ```bash
> javac $(find edu -name "*.java")
> ```

### Run
```bash
java edu.csc301.fs.FileSystemApp
```

## Usage
This is an **interactive console menu** program. Run it, then follow the on-screen prompts and enter the requested numbers/text in the terminal.

## ⚠️ Notes
- This repository is shared publicly as a portfolio/class-project reference. If you’re currently taking a similar course, please follow your course’s academic integrity policy.
