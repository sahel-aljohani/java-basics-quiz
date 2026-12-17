**English** | [العربية](README.ar.md)

# Java Basics Quiz

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Console](https://img.shields.io/badge/App-Console-lightgrey?style=flat)

A console quiz game that tests basic Java knowledge, similar to a quiz on Blackboard. Messages are shown in English and Arabic.

## How it works
1. Choose **Start quiz** from the menu
2. Answer 4 multiple-choice questions about data types, operator precedence, conditions and loops
3. Get instant feedback after each answer
4. See your final score and a message based on how well you did
5. Play again or exit

## Skills shown
- Arrays (`String[]` for questions, `int[]` for correct answers)
- Loops (`for`, `do-while`) and conditions
- Passing a `Scanner` to a method
- Menu-driven program design

## Project structure
```
java-basics-quiz/
├── src/
│   └── JavaQuiz.java     # menu + quiz logic
└── docs/
    ├── WALKTHROUGH.md
    └── WALKTHROUGH.ar.md
```

## How to run
```bash
javac src/JavaQuiz.java
java -cp src JavaQuiz
```

## Code explanation
Read the step-by-step explanation in **[docs/WALKTHROUGH.md](docs/WALKTHROUGH.md)**.

## Ideas for improvement
- Load questions from a file or a database instead of writing them in the code
- Shuffle the questions each time
- Handle non-number input without crashing

---
*University coursework — Information Systems, Taibah University.*
