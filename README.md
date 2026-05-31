# Java Console Calculator

This is my Task 1 submission for the ElevateLabs Java Developer Internship. The idea was simple — build a console-based calculator that takes user input, does basic arithmetic, and keeps running until the user decides to quit.

## What it does

- Add, subtract, multiply, and divide two numbers
- Handles divide-by-zero without crashing — just shows a message and moves on
- If you type something that isn't a number, it asks again instead of breaking
- Keeps looping until you pick Exit

## How to run it

You'll need Java installed (JDK 8 or above). Then just clone the repo, compile, and run:

```bash
git clone https://github.com/<your-username>/java-console-calculator.git
cd java-console-calculator
javac Calculator.java
java Calculator
```

## Sample output

```
Hi! Let's do some math.

==============================
       Console Calculator
==============================
  1. Addition
  2. Subtraction
  3. Multiplication
  4. Division
  5. Exit
==============================
Choose an option: 1

First number: 12
Second number: 8.5

  12.0 + 8.5 = 20.5

Choose an option: 4

First number: 9
Second number: 0

Oops! Cannot divide by zero.

Choose an option: 5
Bye! See you next time.
```

## Concepts used

- Methods for each operation (`add`, `subtract`, `multiply`, `divide`)
- `Scanner` for reading input from the console
- A `while` loop to keep the calculator running
- `switch` to handle the menu choice
- `ArithmeticException` for the divide-by-zero case

## Files

```
java-console-calculator/
├── Calculator.java
└── README.md
```

---

*ElevateLabs Java Developer Internship — Task 1*
