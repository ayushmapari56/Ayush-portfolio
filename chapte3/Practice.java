// // Problem:
// Write a program that takes the total electricity units consumed
// (int) as input and calculates the total bill based on these slabs:
// // • First 100 units: Free (₹0/unit)
// • Next 100 units (101–200): ₹5 per unit
// • Above 200 units: ₹10 per unit

package chapte3;

import java.util.*;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Total Electricity Unit :");
        int unit = sc.nextInt();

        int bill = 0;

        if(unit < 0){
             System.out.println("Invalid number");
        }else if(unit <= 100){
             System.out.println("you dont need to pay");
             bill = 0;

        }else if(unit > 100 && unit <= 200){
            bill = (unit - 100)*5;
             System.out.println("You have to pay ₹5 per unit" + bill);
             
        }else{
            bill = 100 * 5 + (unit - 200) * 10;
            System.out.println("Your total bill is ₹" + bill);
            
        }

        sc.close();
        
    }
    
}
