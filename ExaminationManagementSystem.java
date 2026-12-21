
class Examination {

    // Instance method
    double calculateResult() {
        return 0;
    }

    static void examType() {
        System.out.println("General Examination");
    }

    void display() {
        System.out.println("University Examination System");
    }
}

class TheoryExamination extends Examination {
    double writtenMarks;
    double internalMarks;

    TheoryExamination(double writtenMarks, double internalMarks) {
        this.writtenMarks = writtenMarks;
        this.internalMarks = internalMarks;
    }

    @Override
    double calculateResult() {
        return (writtenMarks * 0.80) + (internalMarks * 0.20);
    }

    static void examType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {
    double practicalMarks;
    double vivaMarks;

    PracticalExamination(double practicalMarks, double vivaMarks) {
        this.practicalMarks = practicalMarks;
        this.vivaMarks = vivaMarks;
    }

    @Override
    double calculateResult() {
        return (practicalMarks * 0.60) + (vivaMarks * 0.40);
    }
}

class ProjectExamination extends Examination {
    double projectMarks;
    double presentationMarks;

    ProjectExamination(double projectMarks, double presentationMarks) {
        this.projectMarks = projectMarks;
        this.presentationMarks = presentationMarks;
    }

    @Override
    double calculateResult() {
        return (projectMarks * 0.70) + (presentationMarks * 0.30);
    }
}

public class ExaminationManagementSystem {

    public static void main(String[] args) {
        Examination[] exams = new Examination[3];
        exams[0] = new TheoryExamination(85, 90);
        exams[1] = new PracticalExamination(80, 95);
        exams[2] = new ProjectExamination(90, 85);
        System.out.println("EXAMINATION RESULTS");
        System.out.println("-------------------");
        for (int i = 0; i < exams.length; i++) {
            System.out.println(
                "Examination " + (i + 1) +  " Result: " + exams[i].calculateResult()
            );
        }

        System.out.println();
        System.out.println("METHOD OVERRIDING");
        Examination e = new TheoryExamination(85, 90);
        System.out.println(
            "Result: " + e.calculateResult()
        );

        System.out.println();
        System.out.println("METHOD HIDING");
        Examination ref = new TheoryExamination(85, 90);
        Examination.examType();
        TheoryExamination.examType();
        System.out.println();
        System.out.println("COMPILE-TIME METHOD SELECTION");
        System.out.println("Reference type: Examination");
        System.out.println("Actual object: TheoryExamination");
        System.out.println();
        e.display();
    }
}
