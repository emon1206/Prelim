
package bayonprelim;
import java.util.Scanner;

public class BayonPrelim {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Prelim Score: ");
        double prelim = sc.nextFloat();
        System.out.print("Enter Midterm Score: ");
        double midterm = sc.nextFloat();
        
        double tot = prelim + midterm;
        double ave = tot / 2;
        
        System.out.println("\nTotal Average: " +ave);
        
        
        
    }
    
}
