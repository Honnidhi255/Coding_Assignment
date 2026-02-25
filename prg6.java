import java.util.*;
public class prg6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%1==0&&n%i==0)
              count+=1; 
           
        }
        if(count<=2)
            System.out.println("It's prime number");
        else
            System.out.println("Not a prime number");

        
    }
    
}
