
import java.util.Arrays;

public class HeaderComparison {
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {
        byte[] header1 = {(byte) 200};
        byte[] header2 = {(byte) 50};
        byte[] header3 = {(byte) 127};
        assert compareUnsignedHeaders(header1, header2) > 0;
        assert compareUnsignedHeaders(header1, header3) > 0;
        System.out.println("200 is greater than 50: PASS");
        System.out.println("200 is greater than 127: PASS");
        System.out.println("All assertions passed!");
    }
}
