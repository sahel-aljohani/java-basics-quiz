**English** | [العربية](WALKTHROUGH.ar.md)

# Code Walkthrough — Java Basics Quiz

`src/JavaQuiz.java` has two methods:

| Method | Job |
|---|---|
| `main` | Shows the menu and repeats until the user exits |
| `startQuiz` | Asks the questions, checks the answers and shows the score |

---

## 1. `main` — the menu
```java
Scanner in = new Scanner(System.in);
int choice;

do {
    System.out.println("\n=== اختبار===");
    System.out.println("1) Start quiz (بدء الاختبار)");
    System.out.println("2) Exit (خروج)");
    System.out.print("Enter your choice: ");

    choice = in.nextInt();

    if (choice == 1) {
        startQuiz(in);
    } else if (choice == 2) {
        System.out.println("Goodbye! (إلى اللقاء)");
    } else {
        System.out.println("Invalid choice, try again. (اختيار غير صحيح)");
    }
} while (choice != 2);
```
- **`do-while`** shows the menu at least once and keeps repeating until the user enters `2`. After a quiz finishes, the menu appears again, so the user can play again.
- `1` starts the quiz, `2` exits, any other number shows an error and the menu again.
- The same `Scanner` is **passed** to `startQuiz(in)`. Creating a second `Scanner` on `System.in` is a common mistake that can cause reading problems.

---

## 2. `startQuiz` — the questions
```java
String[] questions = {
    "Which data type is best for storing age?\n" +
    "1) int\n" +
    "2) double\n" +
    "3) String",
    ...
};

int[] correctAnswers = {
    1,
    2,
    1,
    3
};
```
Two **parallel arrays**: `questions[i]` and `correctAnswers[i]` belong to the same question. Each question is one string, with `\n` starting a new line for each choice.

| # | Question | Correct answer | Why |
|---|---|---|---|
| 1 | Best data type for age? | 1) `int` | Age is a whole number |
| 2 | Result of `5 + 3 * 2`? | 2) `11` | `*` runs before `+`: 3 × 2 = 6, then 5 + 6 = 11 |
| 3 | Keyword for a simple condition? | 1) `if` | `for` is a loop, `switch` is for many cases |
| 4 | Best loop when you know the number of repetitions? | 3) `for` | The counter is built into the loop |

---

## 3. Asking and checking
```java
int score = 0;

for (int i = 0; i < questions.length; i++) {
    System.out.println("\nQuestion " + (i + 1) + ":");
    System.out.println(questions[i]);
    System.out.print("Your answer: ");

    int userAnswer = in.nextInt();

    if (userAnswer == correctAnswers[i]) {
        score++;
        System.out.println("Correct! (إجابة صحيحة )");
    } else {
        System.out.println("Wrong. (إجابة خاطئة )");
    }
}
```
- `score` starts at 0 and goes up by one for each correct answer.
- `questions.length` is used instead of the number 4, so adding a new question only needs changes to the two arrays.
- `(i + 1)` shows numbers starting at 1, because array indexes start at 0.

---

## 4. Final result
```java
System.out.println("\nYour final score is: " + score + " out of " + questions.length);

if (score == questions.length) {
    System.out.println("Excellent! You know your Java basics. (ممتاز)");
} else if (score >= 2) {
    System.out.println("Good! But you can review and try again. (جيد، راجع وحاول مرة أخرى )");
} else {
    System.out.println("Don't worry, review the lessons and try again. (لا تقلق، راجع الدروس وحاول مرة أخرى )");
}
```
| Score | Message |
|---|---|
| 4 / 4 | Excellent |
| 2 – 3 | Good, review and try again |
| 0 – 1 | Don't worry, review the lessons |

---

## 5. Program flow
```
Menu ──1──► startQuiz ──► for each question: show → read → check → score++
  ▲                                                      │
  │                                                      ▼
  └──────────────────────────────────────── show score and message
Menu ──2──► Goodbye (program ends)
```
