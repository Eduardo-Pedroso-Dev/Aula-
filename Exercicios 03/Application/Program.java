
package Application;
 
import java.util.Locale; 
import java.util.Scanner; 
import Entities.Nota;
 
public class Program { 

    public static void main(String[] args) { 
 
        Locale.setDefault(Locale.US); 
        Scanner sc = new Scanner(System.in); 

        Nota emp = new Nota(); 

        System.out.print("Name: "); 
        emp.name = sc.nextLine();
        emp.nota1 = sc.nextDouble();
        emp.nota2 = sc.nextDouble();           
        emp.nota3 = sc.nextDouble();


        System.out.printf("Final Grade = %.2f%n", emp.finalGrade());

        if (emp.finalGrade() < 60.0) {
            System.out.println("Failed");
            System.out.printf("Missing %.2f Points%n", emp.missingPoints());
        } else {
            System.out.println("Pass");
        }

        sc.close();
    } 
}   