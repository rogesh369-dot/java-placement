public class GradeProcessor {

    static void process(String name, int m1, int m2, int m3,
                        double w1, double w2, double w3) {
        double average = (m1*w1 + m2*w2 + m3*w3) / (w1+w2+w3);
        String grade = average >= 90 ? "A" :
                       average >= 75 ? "B" :
                       average >= 60 ? "C" : "F";
        int passedSubjects = (m1 >= 35 ? 1 : 0) + (m2 >= 35 ? 1 : 0) + (m3 >= 35 ? 1 : 0);
        boolean pass = average >= 40 && passedSubjects >= 2;
        System.out.println(name + ": average=" + average + ", grade=" + grade + ", pass=" + pass);

    }

    public static void main(String[] args) {
        double w1 = 1, w2 = 1, w3 = 1;
        process("Anu", 95, 92, 90, w1, w2, w3);
        process("Bala", 80, 76, 70, w1, w2, w3);
        process("Chitra", 60, 65, 55, w1, w2, w3);
        process("Devi", 100, 20, 20, w1, w2, w3);

    }

}