package tvstream;

import java.util.Scanner;

public class Tvstream {
    public static void main(String[] args) {
        Series seriesManager = new Series();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== TV Stream Menu =====");
            System.out.println("1. Capture a new series");
            System.out.println("2. Search for a series");
            System.out.println("3. Update series");
            System.out.println("4. Delete a series");
            System.out.println("5. Print series report");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            switch (choice) {
                case "1" -> seriesManager.CaptureSeries();
                case "2" -> seriesManager.SearchSeries();
                case "3" -> seriesManager.UpdateSeries();
                case "4" -> seriesManager.DeleteSeries();
                case "5" -> seriesManager.SeriesReport();
                case "6" -> {
                    System.out.println("Exiting TV Stream...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }
}
