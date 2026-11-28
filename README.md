# The Final Escape 🔐

A beginner-friendly Java Swing OOP project.

## About
The Final Escape is a single-player desktop escape-room game. The player solves three puzzles in three rooms:
1. The Forgotten Library (riddle)
2. The Secret Laboratory (math challenge)
3. The Final Chamber (code challenge)

Each correct answer unlocks the next room and awards 100 points. The player has three incorrect attempts across the game. A hint can be opened from the game screen.

## Requirements
- JDK 17 or later
- IntelliJ IDEA Community Edition or another Java IDE
- No external libraries or database required

## Run with IntelliJ IDEA
1. Extract this project ZIP.
2. Open IntelliJ IDEA and choose **Open**.
3. Select the extracted `FinalEscape` folder.
4. In the Project panel, open `src`.
5. Open `EscapeRoomGUI.java`.
6. Click the green Run icon beside `main()`, or right-click the file and select **Run 'EscapeRoomGUI.main()'**.

Keep all `.java` files together inside the `src` folder. They use the default package.

## Run from terminal
Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out EscapeRoomGUI
```

## Project structure

```text
FinalEscape/
├── src/
│   ├── EscapeRoomGUI.java
│   ├── EscapeGame.java
│   ├── Player.java
│   ├── Room.java
│   ├── Puzzle.java
│   ├── RiddlePuzzle.java
│   ├── MathPuzzle.java
│   └── CodePuzzle.java
├── README.md
├── Viva_Preparation.txt
├── GITHUB_GUIDE.md
└── .gitignore
```

## OOP concepts demonstrated
- **Encapsulation:** class fields are private and accessed through methods.
- **Abstraction:** `Puzzle` is an abstract class.
- **Inheritance:** `RiddlePuzzle`, `MathPuzzle`, and `CodePuzzle` extend `Puzzle`.
- **Polymorphism:** each puzzle subclass overrides `getPuzzleType()`.
- **Constructor overloading:** `Player` has two constructors.
- **Method overriding:** puzzle subclasses provide their own `getPuzzleType()` implementation.
- **Objects and object interaction:** `EscapeGame` creates and uses `Player`, `Room`, and `Puzzle` objects.
- **ArrayList:** rooms are stored in an `ArrayList<Room>`.
- **GUI event handling:** Swing buttons and the answer field respond to user actions.

## Important
This is a local, single-player desktop application. It does not include online accounts, a database, or saved high scores. Make sure you run the project and understand the classes before presenting it.
