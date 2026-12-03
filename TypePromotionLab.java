
public class TypePromotionLab {

    static void show(Object value) {
        System.out.println(value + " -> " + value.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        byte b1 = 10, b2 = 20;
        show(b1 + b2);                 
        char ch = 'A';
        show(ch + 1);                  
        int x = 5;
        x *= 2.5;                      
        System.out.println("x after x *= 2.5: " + x);
        show(7 / 2);                   
        show(7 / 2.0);                 
        int large = 16777217;
        float f = large;               
        System.out.println("int: " + large + ", float: " + f);
        show(f);

    }

}