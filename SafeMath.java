public class SafeMath {

    static long add(int a, int b) {
        long answer = (long) a + b;
        if (answer > Integer.MAX_VALUE || answer < Integer.MIN_VALUE)
            throw new ArithmeticException("int addition overflow");
        return answer;
    }

    static long multiply(int a, int b) {
        long answer = (long) a * b;
        if (answer > Integer.MAX_VALUE || answer < Integer.MIN_VALUE)
            throw new ArithmeticException("int multiplication overflow");
        return answer;

    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE)
            throw new ArithmeticException("byte conversion would truncate: " + value);
        return (byte) value;
    }

    public static void main(String[] args) {
        try { System.out.println(add(Integer.MAX_VALUE, 1)); }
        catch (ArithmeticException e) { System.out.println(e.getMessage()); }
        try { System.out.println(multiply(100000, 100000)); }
        catch (ArithmeticException e) { System.out.println(e.getMessage()); }
        try { System.out.println(toByte(200)); }
        catch (ArithmeticException e) { System.out.println(e.getMessage()); }

    }

}