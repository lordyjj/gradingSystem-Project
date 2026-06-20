import java.util.*;
public class gradingSystem{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

    System.out.println("===Welcome to the Student Grading System===");

    System.out.print("Enter Filipino grade: ");
    double fil = sc.nextDouble();
    sc.nextLine();

    System.out.print("Enter Math grade: ");
    double mat = sc.nextDouble();
    sc.nextLine();

    System.out.print("Enter Science grade: ");
    double sci = sc.nextDouble();
    sc.nextLine();

    double total = (fil + mat + sci) / 3;

    if(total >= 100){
        System.out.println("Your Total Grade is: "+ total +"% "+ "\nRate: Over Grade.");
    }else if(total >= 98){
        System.out.println("Your Total Grade is: "+ total +"% "+ "\nRate: Highest honors.");
    }else if(total >= 95){
        System.out.println("Your Total Grade is: "+ total +"% "+ "\nRate: High honors.");
    }else if(total >= 90){
        System.out.println("Your Total Grade is:"+ total +"% "+ "\nRate: Honors.");
    }else if(total >= 85){
        System.out.println("Your Total Grade is:"+ total +"% "+ "\nRate: Very Good.");
    }else if(total >= 75){
        System.out.println("Your Total Grade is:"+ total +"% "+ "\nRate: Good.");
    }else{
        System.out.println("Your Total Grade is:"+ total +"% "+ "\nRate: Failed.");
    }
    sc.close();
}
}