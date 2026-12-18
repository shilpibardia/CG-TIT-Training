// Freight Cargo Multi-Zone Distance and Hazard Tariff
// Scenario
// At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
// Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
// 1. Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
// 2. Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
// 3. Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
// Problem Requirement
// Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
// Sample Input


// Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
// Sample Output


// Zone Base Charge  : Rs 1080.00
// Heavy Fee (10%)   : Rs 108.00
// Hazard Escort Fee : Rs 500.00
// Priority Total    : Rs 2110.00

import java.util.Scanner;
public class task2 {
public static void main(String[] args) {   
    Scanner sc = new Scanner(System.in);
    char zone = sc.next().charAt(0);
    double weight = sc.nextDouble();
    boolean Hazardous = sc.nextBoolean();
    boolean Priority = sc.nextBoolean();

    double baseCharge = 0.0;

    if(zone == 'N'){
        baseCharge = weight * 12;
    } 
    else if(zone == 'S'){
        baseCharge = weight * 15;
    } 
    else if(zone == 'E'){
        baseCharge = weight * 18;
    } 
    else if(zone == 'W'){
        baseCharge = weight * 14;
    }

    double heavyFee = 0.0;
    if(weight > 50){
        heavyFee = baseCharge * 0.10;
    }   

    double hazardFee = 0.0;
    if(Hazardous){
        hazardFee = 500.0;
    }   

    double totalCharge = baseCharge + heavyFee + hazardFee;

    if(Priority){
        totalCharge *= 1.25;
    }

    System.out.println("Zone Base Charge  : Rs " + String.format("%.2f", baseCharge));
    System.out.println("Heavy Fee (10%)   : Rs " + String.format("%.2f", heavyFee));
    System.out.println("Hazard Escort Fee : Rs " + String.format("%.2f", hazardFee));   
    System.out.println("Priority Total    : Rs " + String.format("%.2f", totalCharge));
}
}
