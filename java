import java.util.Scanner;
import java.util.Arrays;

public class EcoTrack {

    static final int BINS = 5;

    static final String[] LOCATION = {
        "Market Road",
        "Bus Stand",
        "City Park",
        "Hospital Gate",
        "College Campus"
    };

    // Classify a bin based on its fill level
    static String getStatus(int fill) {
        if (fill >= 80)
            return "FULL";
        else if (fill >= 50)
            return "MEDIUM";
        else if (fill >= 20)
            return "LOW";
        else
            return "EMPTY";
    }

    // Calculate estimated hours before overflow
    static int hoursToOverflow(int fill) {
        return (100 - fill) / 5;
    }

    // Display overflow alert
    static void overflowAlert(int fill, int id) {
        if (fill >= 90) {
            System.out.println(
                "ALERT: Bin " + (id + 1) +
                " (" + LOCATION[id] +
                ") is about to OVERFLOW! Dispatch truck now."
            );
        }
    }

    // Generate optimized collection route
    static void collectionRoute(int[] fill) {

        Integer[] order = new Integer[BINS];

        for (int i = 0; i < BINS; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> fill[b] - fill[a]);

        System.out.println("\n--- OPTIMIZED COLLECTION ROUTE ---");

        int stop = 1;

        for (int idx : order) {

            if (fill[idx] >= 50) {
                System.out.println(
                    "Stop " + stop++ +
                    " -> Bin " + (idx + 1) +
                    " (" + LOCATION[idx] + ") - " +
                    fill[idx] + "% full"
                );
            }
        }

        if (stop == 1) {
            System.out.println("No bins need collection right now.");
        }
    }

    // Hazardous waste mode
    static void hazardousMode() {

        System.out.println(
            "\nHazardous waste detected at Hospital Gate!"
        );

        System.out.println(
            "Special collection vehicle dispatched..."
        );

        System.out.println(
            "Area marked RESTRICTED until safe disposal is complete.\n"
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] fill = new int[BINS];

        System.out.println(
            "===== ECO-TRACK - SMART WASTE MANAGEMENT MONITORING SYSTEM ====="
        );

        while (true) {

            System.out.println("\n1. Enter Bin Fill Levels");
            System.out.println("2. Show Bin Status");
            System.out.println("3. Generate Collection Route");
            System.out.println("4. Hazardous Waste Mode");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println(
                        "\nEnter fill level (0-100) for " + BINS + " bins:"
                    );

                    for (int i = 0; i < BINS; i++) {

                        System.out.print(
                            "Bin " + (i + 1) +
                            " (" + LOCATION[i] + "): "
                        );

                        int value = sc.nextInt();

                        if (value < 0 || value > 100) {
                            System.out.println(
                                "Invalid fill level! Enter 0 to 100."
                            );
                            i--;
                        } else {
                            fill[i] = value;
                        }
                    }

                    break;

                case 2:

                    System.out.println("\n--- BIN STATUS ---");

                    for (int i = 0; i < BINS; i++) {

                        System.out.println(
                            "Bin " + (i + 1) +
                            " -> " + LOCATION[i] +
                            " -> Fill: " + fill[i] + "%" +
                            " -> Status: " + getStatus(fill[i]) +
                            " -> Overflow in ~" +
                            hoursToOverflow(fill[i]) + " hrs"
                        );

                        overflowAlert(fill[i], i);
                    }

                    break;

                case 3:

                    collectionRoute(fill);

                    break;

                case 4:

                    hazardousMode();

                    break;

                case 5:

                    System.out.println(
                        "\nExiting system... Keep the city clean!"
                    );

                    sc.close();
                    return;

                default:

                    System.out.println(
                        "Invalid choice! Try again."
                    );
            }
        }
    }
}
