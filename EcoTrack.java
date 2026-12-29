import java.util.Arrays;
import java.util.Scanner;

/**
 * Eco-Track - Smart Waste Management Monitoring System
 * Institution: Narsimha Reddy Engineering College
 * Project Type: Project-Based Learning (PBL)
 *
 * Console-based Java application that monitors fill levels for five waste bins,
 * classifies bin status, raises overflow alerts, generates a priority-based
 * collection route, and handles hazardous waste mode.
 */
public class EcoTrack {

    static final int BINS = 5;

    static final String[] LOCATION = {
        "Market Road",
        "Bus Stand",
        "City Park",
        "Hospital Gate",
        "College Campus"
    };

    /**
     * Classifies a bin based on its fill percentage.
     *
     * @param fill Bin fill percentage (0-100)
     * @return Status string: FULL, MEDIUM, LOW, or EMPTY
     */
    static String getStatus(int fill) {
        if (fill >= 80) {
            return "FULL";
        } else if (fill >= 50) {
            return "MEDIUM";
        } else if (fill >= 20) {
            return "LOW";
        } else {
            return "EMPTY";
        }
    }

    /**
     * Estimates hours remaining before a bin overflows (assuming 5% fill per hour).
     *
     * @param fill Bin fill percentage (0-100)
     * @return Estimated hours before overflow
     */
    static int hoursToOverflow(int fill) {
        return (100 - fill) / 5;
    }

    /**
     * Displays an overflow alert if the bin fill level is 90% or higher.
     *
     * @param fill Bin fill percentage (0-100)
     * @param id   Zero-based bin index
     */
    static void overflowAlert(int fill, int id) {
        if (fill >= 90) {
            System.out.println(
                "ALERT: Bin " + (id + 1) +
                " (" + LOCATION[id] +
                ") is about to OVERFLOW! Dispatch truck now."
            );
        }
    }

    /**
     * Generates a priority-based collection route sorted from highest to lowest
     * fill level. Only bins at 50% or above are included in the route.
     *
     * @param fill Array containing fill levels for all bins
     */
    static void collectionRoute(int[] fill) {
        Integer[] order = new Integer[BINS];

        for (int i = 0; i < BINS; i++) {
            order[i] = i;
        }

        // Sort bin indices in descending order of fill percentage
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

    /**
     * Triggers hazardous waste alert and response procedure for Hospital Gate.
     */
    static void hazardousMode() {
        System.out.println("\nHazardous waste detected at Hospital Gate!");
        System.out.println("Special collection vehicle dispatched...");
        System.out.println("Area marked RESTRICTED until safe disposal is complete.\n");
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
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
