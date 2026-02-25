import java.util.*;
public class prg2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a, b, c;
        System.out.println("Enter three numbers");
        a = in.nextInt();
        b = in.nextInt();
        c = in.nextInt();
        
        if (a >= b && a >= c)
            System.out.println("The largest is a");
        else if (b >= a && b >= c)
            System.out.println("The largest is b");
        else
            System.out.println("The largest is c");

    }

    
}
