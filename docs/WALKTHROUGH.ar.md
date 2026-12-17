[English](WALKTHROUGH.md) | **العربية**

<div dir="rtl">

# شرح الكود: اختبار أساسيات جافا

الملف `src/JavaQuiz.java` فيه دالتين:

| الدالة | وظيفتها |
|---|---|
| `main` | تعرض القائمة وتكررها لين يطلع المستخدم |
| `startQuiz` | تسأل الأسئلة، وتصحح الإجابات، وتعرض الدرجة |

---

## 1. الدالة `main`: القائمة

</div>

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

<div dir="rtl">

- **`do-while`** تعرض القائمة مرة وحدة على الأقل، وتتكرر لين يدخل المستخدم `2`. ولما يخلص الاختبار ترجع القائمة، فيقدر يعيد.
- `1` يبدأ الاختبار، و`2` يطلع، وأي رقم ثاني تطلع رسالة خطأ وترجع القائمة.
- نفس الـ `Scanner` **ينرسل** للدالة `startQuiz(in)`. لأن إنشاء `Scanner` ثاني على `System.in` غلطة منتشرة، وممكن تسبب مشاكل في القراءة.

---

## 2. الدالة `startQuiz`: الأسئلة

</div>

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

<div dir="rtl">

هنا **مصفوفتين متوازيتين**: `questions[i]` و`correctAnswers[i]` لنفس السؤال. وكل سؤال عبارة عن نص واحد، و`\n` تنزل سطر جديد لكل اختيار.

| # | السؤال | الإجابة الصحيحة | ليش |
|---|---|---|---|
| 1 | أفضل نوع بيانات لتخزين العمر؟ | 1) `int` | لأن العمر رقم صحيح |
| 2 | ناتج `5 + 3 * 2`؟ | 2) `11` | الضرب قبل الجمع: 3 × 2 = 6، وبعدها 5 + 6 = 11 |
| 3 | أي كلمة تستخدم للشرط البسيط؟ | 1) `if` | `for` حلقة، و`switch` للحالات الكثيرة |
| 4 | أفضل حلقة لما تعرف عدد التكرار؟ | 3) `for` | العداد موجود داخل الحلقة نفسها |

---

## 3. طرح السؤال وتصحيحه

</div>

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

<div dir="rtl">

- `score` يبدأ من 0، ويزيد واحد مع كل إجابة صحيحة.
- استخدمنا `questions.length` بدل الرقم 4، فلو أضفت سؤال جديد تعدل المصفوفتين بس.
- `(i + 1)` عشان الترقيم يبدأ من 1، لأن أماكن المصفوفة تبدأ من 0.

---

## 4. النتيجة النهائية

</div>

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

<div dir="rtl">

| الدرجة | الرسالة |
|---|---|
| 4 من 4 | ممتاز |
| 2 أو 3 | جيد، راجع وحاول مرة ثانية |
| 0 أو 1 | لا تقلق، راجع الدروس |

---

## 5. مسار البرنامج

</div>

```
القائمة ──1──► startQuiz ──► لكل سؤال: عرض، قراءة، تصحيح، score++
   ▲                                                  │
   │                                                  ▼
   └──────────────────────────────────── عرض الدرجة والرسالة
القائمة ──2──► مع السلامة (البرنامج يخلص)
```
