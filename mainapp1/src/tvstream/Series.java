package tvstream;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    // Capture a new series
    public void CaptureSeries() {
        System.out.print("Enter Series ID: ");
        String id = input.nextLine();
        System.out.print("Enter Series Name: ");
        String name = input.nextLine();

        int age = getValidInt("Enter Age Restriction (2-18): ", 2, 18);
        int episodes = getValidInt("Enter Number of Episodes (>=1): ", 1, Integer.MAX_VALUE);

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series added successfully!");
    }

    // Search series by ID
    public void SearchSeries() {
        System.out.print("Enter Series ID to search: ");
        String id = input.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Series not found.");
    }

    // Update age restriction or number of episodes
    public void UpdateSeries() {
        System.out.print("Enter Series ID to update: ");
        String id = input.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("Updating series: " + s.SeriesName);
                int newAge = getValidInt("Enter new Age Restriction (2-18): ", 2, 18);
                int newEpisodes = getValidInt("Enter new Number of Episodes (>=1): ", 1, Integer.MAX_VALUE);
                s.SeriesAge = newAge;
                s.SeriesNumberOfEpisodes = newEpisodes;
                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series not found.");
    }

    // Delete series by ID
    public void DeleteSeries() {
        System.out.print("Enter Series ID to delete: ");
        String id = input.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                seriesList.remove(s);
                System.out.println("Series deleted!");
                return;
            }
        }
        System.out.println("Series not found.");
    }

    // Print all series
    public void SeriesReport() {
        System.out.println("\n--- Series Report ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        for (SeriesModel s : seriesList) {
            System.out.println(s);
        }
    }

    // Helper method to validate integer input
    private int getValidInt(String prompt, int min, int max) {
        int value = 0;
        while (true) {
            System.out.print(prompt);
            String inputStr = input.nextLine();
            try {
                value = Integer.parseInt(inputStr);
                if (value >= min && value <= max) break;
                else System.out.println("Input must be between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input. Only numbers allowed.");
            }
        }
        return value;
    }
}
