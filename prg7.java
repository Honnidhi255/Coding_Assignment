import java.util.*;
public class prg7 {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int rows=in.nextInt();
        System.out.println("Enetr the number of rows:");

        for (int i = 1; i <= rows; i++) {
            // print spaces
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            // move to next line
            System.out.println();
        }
        
    }
    
}
