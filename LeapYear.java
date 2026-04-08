
import java.util.*;

public class LeapYear {
public static void main(String []args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a year:");

    int year = sc.nextInt();

    boolean x = (year % 4 == 0);
    boolean y = (year % 100 != 0);

boolean z = (year % 100 == 0 && year % 400 == 0);

if(x && (y || z)) {
    System.out.println("Yes...its a Leap year!");

} else {
    System.out.println("Not a leap year.");
}
}
}