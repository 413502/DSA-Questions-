import java.util.*;

public class Switch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    System.out.print("Enter a character:");
    char ch = sc.next().charAt(0);

    switch(ch) {
        case 'a': System.out.print("Burger");
        break;
        case 'b': System.out.print("Icecream");
        break;
        default: System.out.print("Invalid character");
    }
    }
}