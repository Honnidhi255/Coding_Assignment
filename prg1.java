import java.util.*;
public class prg1 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = in.nextInt();

        if (n == 0)
            System.out.println("Zero");
        else if (n > 0)
            System.out.println("positive");
        else
            System.out.println("negative");
    }
   
}
