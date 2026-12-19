// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// 1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// 2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input


// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output


// Nightly Rate : Rs 5850.00
// 3-Night Total: Rs 17550.00

package Day2;
import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = Character.toUpperCase(sc.next().charAt(0));
        int nights = sc.nextInt();
        boolean peakSeason = sc.next().equalsIgnoreCase("yes");
        boolean weekend = sc.next().equalsIgnoreCase("yes");
        boolean breakfast = sc.next().equalsIgnoreCase("yes");

        double baseRate = 0;
        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                return;
        }
        double nightlyRate = baseRate;
        if (peakSeason) {
            nightlyRate *= 1.25;
        }
        if (weekend) {
            nightlyRate += 500;
        }
        if (breakfast) {
            nightlyRate += 350;
        }
        double total = nightlyRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
