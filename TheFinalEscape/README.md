# The Final Escape

A small Java Swing escape-room game. Solve a puzzle in each of three rooms and combine the clues to get out.

1. **The Forgotten Library** - solve a riddle to find the key
2. **The Secret Laboratory** - solve a math puzzle
3. **The Final Chamber** - combine the clues from both rooms to open the door

## How to run

You need the JDK (Java 11 or newer) installed.

```bash
# from the project folder
mkdir out
javac -d out $(find src -name "*.java")     # Windows PowerShell: javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out finalescape.Main
```

Or open the folder in IntelliJ IDEA / VS Code / Eclipse and run `src/finalescape/Main.java`.

## Java concepts used (Chapters 1-10)

| Concept | Where |
|---|---|
| Polymorphism | `Room` is abstract; `LibraryRoom`, `LabRoom`, `FinalChamber` override it. `Game` holds a `Room[]` array. |
| Static variables / methods | `Room.roomsSolved`, `Room.clean()`, `Player.rankFor()` |
| `this` keyword | `Player` and `Room` constructors, `Player.addClue()` returns `this` |
| Passing objects to methods | `Room.attempt(answer, player)` |
| Arrays | clue and room arrays |
| Inheritance, abstract classes, interfaces | `Room`, `Hintable` |
| Exception handling | `InvalidAnswerException` |
| Packages | `finalescape.model`, `finalescape.ui` |

## Answers (spoilers!)

Library: echo | Lab: 8 | Final code: 3811
