// 14. Train Arrival 24-Hour Time Addition With Day Wrap
// Scenario
// Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
// Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
// 1. Convert to Total Minutes: (hour * 60 + minute) + duration.
// 2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
// Problem Requirement
// Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
// Sample Input

// Departure: 22:45 | Travel Duration: 195 minutes
// Sample Output

// Arrival Time: 02:00 (+1 day)

package Day4;
import java.util.Scanner;

public class TrainArrivalCalculator {

    public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

    int departure_hour=sc.nextInt();
    int departure_minute=sc.nextInt();

    int duration = sc.nextInt();

    int totalMinutes = (departure_hour * 60 + departure_minute) + duration;

    int daysAhead = totalMinutes / 1440;
    int remaining_minutes = totalMinutes % 1440;
    int arrHour = remaining_minutes / 60;
    int arrMin = remaining_minutes % 60;

    if (daysAhead == 0) {
        System.out.printf("Arrival Time: %02d:%02d%n", arrHour, arrMin);
    } 
    else if (daysAhead == 1) {
        System.out.printf("Arrival Time: %02d:%02d (+1 day)%n", arrHour, arrMin);
    } 
    else {
        System.out.printf("Arrival Time: %02d:%02d (+%d days)%n", arrHour, arrMin, daysAhead);
        }
    }
}
