# Java Chess — Object-Oriented Programming Project

## Project Overview

Java Chess is a desktop chess application developed in Java using Object-Oriented Programming (OOP) principles and the Swing GUI toolkit.

The application allows two players to play chess locally on the same computer. It includes a graphical chessboard, legal move validation, game status tracking, move history, undo functionality, and saving/loading game sessions.

**Course:** SFT6207 — Object-Oriented Programming  
**Language:** Java  
**GUI Framework:** Java Swing  
**Minimum Java Version:** Java 8

## Features

- Graphical chessboard with an 8×8 layout.
- Two-player local gameplay.
- Six standard chess piece types.
- Legal move validation.
- Check, checkmate, and stalemate detection.
- Castling.
- En passant.
- Pawn promotion.
- Move history.
- Undo functionality.
- Save and load game sessions.
- Input validation and exception handling.

## Technologies

- Java 8 or newer.
- Java Swing for the graphical user interface.
- Java Collections Framework.
- Generics.
- Java Stream API and lambda expressions.
- Java Object Serialization for saving game data.

## Object-Oriented Programming Principles

The project demonstrates the following OOP concepts:

### 1. Encapsulation

Classes use private fields and public methods to control access to internal data.

For example, the `Piece` class stores its color and movement state in private fields.

### 2. Inheritance

The abstract `Piece` class serves as the parent class for all six chess pieces:

- `Pawn`
- `Knight`
- `Bishop`
- `Rook`
- `Queen`
- `King`

### 3. Polymorphism

Different chess pieces implement their own versions of methods such as `generateMoves()`, `getType()`, and `getSymbol()`.

The `Board` class can work with different piece types through the common `Piece` abstraction.

### 4. Abstraction

The abstract `Piece` class defines common behavior for chess pieces.

The `MoveValidator` interface defines the contract for legal move validation.

### 5. Exception Handling

The project includes the custom `InvalidMoveException` class and uses exception handling when processing game operations and file input/output.

## Project Structure

```text
ChessProject/
│
└── src/
    └── chess/
        ├── Main.java
        ├── ChessFrame.java
        ├── BoardPanel.java
        ├── GameController.java
        ├── Board.java
        ├── Move.java
        ├── MoveValidator.java
        ├── Piece.java
        ├── Pawn.java
        ├── Knight.java
        ├── Bishop.java
        ├── Rook.java
        ├── Queen.java
        ├── King.java
        ├── PieceColor.java
        ├── PieceType.java
        ├── GameStatus.java
        ├── InvalidMoveException.java
        └── SaveManager.java
```

## How to Run

### Requirements

- Java Development Kit (JDK) 8 or newer.
- A Java IDE or command-line terminal.

### Compile

Open a terminal in the project root directory and execute:

**Windows PowerShell:**

```powershell
New-Item -ItemType Directory -Force out
javac -encoding UTF-8 -d out src\chess\*.java
```

**Linux / macOS:**

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/chess/*.java
```

### Run

```bash
java -cp out chess.Main
```

Alternatively, open the project in an IDE, locate `Main.java`, and run its `main()` method.

## Game Architecture

The application separates the graphical interface from the chess logic.

- `Main` — application entry point.
- `ChessFrame` — main application window and interface controls.
- `BoardPanel` — graphical representation of the chessboard.
- `GameController` — manages the game flow, move history, and undo operations.
- `Board` — stores the board state and validates chess moves.
- `Piece` — abstract parent class for chess pieces.
- `Move` — represents a chess move.
- `MoveValidator` — interface for move validation.
- `SaveManager` — handles saving and loading game sessions.

## Current Limitations

The current implementation does not include every official FIDE tournament rule.

The following features are not implemented:

- Threefold repetition draw.
- Fifty-move rule.
- Draw by insufficient material.
- Online multiplayer.
- Chess clocks.
- AI opponent.

The game is designed primarily for local two-player gameplay.

## Data Persistence

Game sessions are saved using Java Object Serialization.

The saved data includes the board state, move history, and undo history.

**Security note:** Serialized files should only be loaded from trusted sources.

## Author

**Student:** [Your Name]  
**Course:** SFT6207 — Object-Oriented Programming  
**Project:** Java Chess Application  
**Academic Year:** 2026
