/**12. Water Supply Meter Tiered Commercial Bill
Scenario
CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.
Calculate the bill for a restaurant consuming 65 kL for the current month.
1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
Problem Requirement
Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
Sample Input

Usage: 65 kL
Sample Output

Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
 */

package Day3;
import java.util.Scanner;

public class WaterSupplyMeter {
    
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        double WaterQuantity=sc.nextDouble();

        double usageCharge=0.0;

        double leavy = 0.0;
        double rebate = 0.0;

        if(WaterQuantity<=20){
            usageCharge = WaterQuantity*15;
        }
        else if(WaterQuantity<=50){
            usageCharge=(20*15)+(WaterQuantity-20)*28;
        }
        else{
            usageCharge=(20*15)+(30*28)+(WaterQuantity-50)*42;
            if(WaterQuantity>60){
                leavy= usageCharge*0.12;
            }
        }
        if(WaterQuantity<15){
            rebate=100;
        }  
        double total = usageCharge-rebate+leavy;

        System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f", usageCharge, leavy, total);
         
    }
}
