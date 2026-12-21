/**
9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
1. Season Choice: Branch cleanly on 'S' vs 'W'.
2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input

Season: 'S' (Summer) | Room Temp: 26 C
Sample Output

Season: Summer | Temp: 26 C -> Mode: Eco Cool
 */

package Day3;
import java.util.Scanner;


public class ThermostatSeasonalSelector {

    static String calculateMode(char season, double temp) {
        if (season == 'S') {
            if (temp > 28) {
                return "High Cool";
            } 
            else if (temp >= 23) {
                return "Eco Cool";
            } 
            else {
                return "Fan Only";
            }
        } 
        else if (season == 'W') {
            if (temp < 16) {
                return "High Heat";
            } 
            else if (temp <= 22) {
                return "Eco Heat";
            } 
            else {
                return "Fan Only";
            }
        }
        return "Invalid Season";
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char season = Character.toUpperCase(sc.next().charAt(0));
        double temp = sc.nextDouble();
        String mode = ThermostatSeasonalSelector.calculateMode(season, temp);
        String seasonName = (season == 'S') ? "Summer" : (season == 'W') ? "Winter" : "Unknown";
        System.out.printf("Season: %s | Temp: %.1f C -> Mode: %s%n", seasonName, temp, mode);
    }

}