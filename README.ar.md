[English](README.md) | **العربية**

<div dir="rtl">

# اختبار أساسيات جافا (Java Basics Quiz)

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Console](https://img.shields.io/badge/App-Console-lightgrey?style=flat)

لعبة اختبار في الكونسول تختبر معلوماتك في أساسيات جافا، شبيهة باختبارات Blackboard. والرسائل تطلع بالإنجليزي والعربي.

## كيف يشتغل
1. اختر **Start quiz** من القائمة
2. جاوب على 4 أسئلة اختيار من متعدد، عن أنواع البيانات، وأولوية العمليات الحسابية، والشروط، والحلقات
3. يطلع لك بعد كل إجابة هل هي صح أو غلط
4. تشوف درجتك النهائية، ورسالة تناسب مستواك
5. تعيد الاختبار أو تطلع

## المهارات المستخدمة
- المصفوفات: `String[]` للأسئلة و`int[]` للإجابات الصحيحة
- الحلقات `for` و`do-while`، والشروط
- إرسال `Scanner` كبراميتر لدالة
- تصميم برنامج بقائمة

## هيكل المشروع
```
java-basics-quiz/
├── src/
│   └── JavaQuiz.java     # القائمة ومنطق الاختبار
└── docs/
    ├── WALKTHROUGH.md
    └── WALKTHROUGH.ar.md
```

## طريقة التشغيل
```bash
javac src/JavaQuiz.java
java -cp src JavaQuiz
```

## شرح الكود
تلقى الشرح خطوة خطوة في **[docs/WALKTHROUGH.ar.md](docs/WALKTHROUGH.ar.md)**.

## أفكار للتطوير
- قراءة الأسئلة من ملف أو قاعدة بيانات بدل ما تكون مكتوبة داخل الكود
- خلط ترتيب الأسئلة كل مرة
- التعامل مع إدخال نص بدل رقم بدون ما يطيح البرنامج

---
*عمل جامعي، نظم المعلومات، جامعة طيبة.*

</div>
