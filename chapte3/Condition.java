package chapte3;

import java.util.*;

public class Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your Salary :");

        int salary = sc.nextInt();
        if(salary>=1200000) {
            System.out.println("You have to pay 10% tax");
        }
        else if(salary >= 1000000){
            System.out.println("You have to pay 5% tax");

        }
        else{
            System.out.println("You have to pay No tax");
        }

        sc.close();
    }
    
}
