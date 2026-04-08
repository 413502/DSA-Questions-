import java.util.*;

public class Prime{
    public static void main (String []args) {
       int n, div;
       boolean isPrime = true;
       
       Scanner sc = new Scanner(System.in);


       System.out.print("Enter a number:");
       n = sc.nextInt();

       if( n <=1) {
        isPrime = false;
       } else {
        div = 2;

       while ( div <= Math.sqrt(n))              // div <= n/2
         {
        if(n % div == 0) {
           isPrime = false;
           break;
        } 
        div++;
    }
        
        } 
        
        if(isPrime)
            System.out.println("Prime Number");
        else
            System.out.println("Not Prime");

    }


    }
