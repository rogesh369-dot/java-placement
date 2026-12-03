public class BitTricks {

    static void swap(int a, int b) {

        System.out.println("Before swap: a=" + a + ", b=" + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swap:  a=" + a + ", b=" + b);

    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;

    }

    static boolean isOdd(int n) { return (n & 1) == 1; }
    static int multiplyBy8(int n) { return n << 3; }
    static int divideBy4(int n) { return n >> 2; }

    public static void main(String[] args) {

        swap(12, 25);
        int[] values = {0, 1, 2, 8, 10, -8};
        for (int n : values)
            System.out.println(n + ": powerOfTwo=" + isPowerOfTwo(n)
                + ", setBits=" + countSetBits(n) + ", odd=" + isOdd(n));
        System.out.println("7 * 8 = " + multiplyBy8(7));
        System.out.println("28 / 4 = " + divideBy4(28));
        int negative = -8;
        System.out.println("-8 >> 2  = " + (negative >> 2));
        System.out.println("-8 >>> 2 = " + (negative >>> 2));

    }

}