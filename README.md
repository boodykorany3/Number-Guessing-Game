# Number Guessing Game

A simple Java console game where the computer generates a random number and the player tries to guess it within a limited number of attempts.

## Program Description
The game picks a random number between `1` and `100`.  
The player enters guesses, and the program gives direct feedback after each attempt:

- `Too high` if the guess is greater than the target number.
- `Too low` if the guess is less than the target number.
- `Correct!` if the guess matches the target number.

The game also:
- Limits the number of attempts to `5`.
- Handles invalid input safely (for example, letters instead of numbers).
- Validates that guesses are inside the allowed range.

## Features
- Random number generation using `Random`.
- Input handling with `Scanner`.
- Clear user feedback for every valid attempt.
- Clean OOP structure (`Main` + `NumberGuessingGame`).

## Project Structure
```text
src/
  Main.java
  NumberGuessingGame.java
```

## How to Run
From the project root:

```bash
javac src/Main.java src/NumberGuessingGame.java
java -cp src Main
```

## Sample Gameplay
```text
Guess the number between 1 and 100.
You have 5 attempts.
Enter your guess: 70
Too high
Enter your guess: 30
Too low
Enter your guess: 50
Correct!
```

## Requirements
- Java 8 or higher
