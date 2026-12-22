
abstract class Question {

    protected String questionText;
    protected final int marks;

    Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

    abstract void evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}

class MCQQuestion extends Question {

    private String correctAnswer;
    MCQQuestion(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Obtained: " + marks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Obtained: 0");
        }
    }

    @Override
    void displayQuestion() {

        super.displayQuestion();
        System.out.println("Type: Multiple Choice Question");
        System.out.println("A. Java");
        System.out.println("B. Python");
        System.out.println("C. C++");
        System.out.println("D. HTML");
    }
}

class DescriptiveQuestion extends Question {
    private String expectedKeyword;
    DescriptiveQuestion(String questionText, int marks,  String expectedKeyword) {
        super(questionText, marks);
        this.expectedKeyword = expectedKeyword;
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.toLowerCase().contains( expectedKeyword.toLowerCase())) {
            System.out.println("Answer contains expected keyword.");
            System.out.println("Marks Obtained: " + marks / 2);
        } else {
            System.out.println("Answer needs improvement.");
            System.out.println("Marks Obtained: 0");
        }
    }

    @Override
    void displayQuestion() {
        super.displayQuestion();
        System.out.println("Type: Descriptive Question");
        System.out.println("Write your answer in detail.");
    }
}

public class OnlineExaminationPlatform {
    public static void main(String[] args) {

        MCQQuestion q1 = new MCQQuestion(
            "Which is a programming language?",
            5,
            "Java"
        );

        DescriptiveQuestion q2 = new DescriptiveQuestion(
            "Explain Object Oriented Programming.",
            10,
            "class"
        );
        System.out.println("===== MCQ QUESTION =====");
        q1.displayQuestion();
        q1.evaluateAnswer("Java");
        System.out.println();
        System.out.println("===== DESCRIPTIVE QUESTION =====");
        q2.displayQuestion();
        q2.evaluateAnswer( "OOP is a programming concept based on classes and objects." );
    }
}
