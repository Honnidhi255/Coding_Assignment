import java.util.Scanner;

class prg8{
    // Recursive factorial function
    public static int fact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * fact(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = in.nextInt();
        System.out.println("Factorial of " + n + " is: " + fact(n));
       
    }
}
