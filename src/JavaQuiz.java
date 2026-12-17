import java.util.Scanner;

/**
 * Java Basics Quiz: a console multiple-choice quiz with English/Arabic messages.
 */
public class JavaQuiz {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int choice;

        // Main menu: repeat until the user chooses Exit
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
    }

    public static void startQuiz(Scanner in) {
        // Questions and their correct answers are kept in parallel arrays
        String[] questions = {
            "Which data type is best for storing age?\n" +
            "1) int\n" +
            "2) double\n" +
            "3) String",

            "What is the result of 5 + 3 * 2 ?\n" +
            "1) 16\n" +
            "2) 11\n" +
            "3) 13",

            "Which keyword is used for a simple condition in Java?\n" +
            "1) if\n" +
            "2) for\n" +
            "3) switch",

            "Which loop is best when you know the number of repetitions?\n" +
            "1) while\n" +
            "2) do-while\n" +
            "3) for"
        };

        int[] correctAnswers = {
            1,
            2,
            1,
            3
        };

        int score = 0;

        System.out.println("\nStarting quiz... (بدء الاختبار)");
        System.out.println("Answer by typing 1, 2 or 3. (أجب باختيار 1 أو 2 أو 3)");

        // Ask each question and compare with the correct answer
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

        System.out.println("\nYour final score is: " + score + " out of " + questions.length);

        // Final feedback based on the score
        if (score == questions.length) {
            System.out.println("Excellent! You know your Java basics. (ممتاز)");
        } else if (score >= 2) {
            System.out.println("Good! But you can review and try again. (جيد، راجع وحاول مرة أخرى )");
        } else {
            System.out.println("Don't worry, review the lessons and try again. (لا تقلق، راجع الدروس وحاول مرة أخرى )");
        }
    }
}
