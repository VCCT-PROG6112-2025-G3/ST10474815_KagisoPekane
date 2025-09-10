
package tvseriesapp;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Series {

    private final List<SeriesModel> seriesList = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.print("Enter (1) to launch menu or any other key to exit\n> ");

        String launch = sc.nextLine().trim();
        if (!"1".equals(launch)) return;

        boolean tvcase = true;
        while (tvcase) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": CaptureSeries(); break;
                case "2": SearchSeries(); break;
                case "3": UpdateSeries(); break;
                case "4": DeleteSeries(); break;
                case "5": SeriesReport(); break;
                case "6": tvcase = !ExitSeriesApplication(); break;
                default:  tvcase = false;
            }
            if (tvcase) {
                System.out.print("\nEnter (1) to launch menu or any other key to exit\n> ");
                if (!"1".equals(sc.nextLine().trim())) break;
            }
        }
    }

    private void showMenu() {
        System.out.println();
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
        System.out.print("> ");
    }

    
    public void CaptureSeries() {
        System.out.println();
        System.out.println("CAPTURE a NEW SERIES");
        System.out.println("*******************************");

        System.out.print("Enter the series id: ");
        String id = sc.nextLine().trim();

        System.out.print("Enter the series name: ");
        String name = sc.nextLine().trim();

        String age = promptValidAge();

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = sc.nextLine().trim();

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!"); 
    }

    private String promptValidAge() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String raw = sc.nextLine().trim();

            if (!raw.matches("\\d+")) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            int val = Integer.parseInt(raw);
            if (val < 2 || val > 18) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            return String.valueOf(val);
        }
    }

    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = sc.nextLine().trim();

        SeriesModel s = findById(id);
        System.out.println("----------------------------------------");
        if (s != null) {
            printSeries(s);
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        System.out.println("----------------------------------------");
    }

    
    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = sc.nextLine().trim();
        SeriesModel s = findById(id);

        if (s == null) {
            System.out.println("----------------------------------------");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("----------------------------------------");
            return;
        }

        System.out.print("Enter the series name: ");
        s.SeriesName = sc.nextLine().trim();

        s.SeriesAge = promptValidAge();

        System.out.print("Enter the number of episodes: ");
        s.SeriesNumberOfEpisodes = sc.nextLine().trim();

        System.out.println("(Update complete.)");
    }

    public void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = sc.nextLine().trim();
        SeriesModel s = findById(id);

        if (s == null) {
            System.out.println("----------------------------------------");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("----------------------------------------");
            return;
        }

        System.out.print("Are you sure you want to delete series " + id +
                         " from the system? Yes (y) to delete.\n> ");
        String ans = sc.nextLine().trim().toLowerCase();
        if ("y".equals(ans)) {
            seriesList.remove(s);
            System.out.println("----------------------------------------");
            System.out.println("Series with Series Id: " + id + " WAS deleted!");
            System.out.println("----------------------------------------");
        } else {
            System.out.println("(Delete cancelled.)");
        }
    }

    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("\n(No series captured yet.)");
            return;
        }
        System.out.println();
        int n = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + n++);
            System.out.println("----------------------------------------");
            printSeries(s);
            System.out.println("----------------------------------------");
            System.out.println();
        }
    }

    public boolean ExitSeriesApplication() {
        System.out.println("\nExiting application...");
        return true;
    }

    private SeriesModel findById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId != null && s.SeriesId.equals(id)) return s;
        }
        return null;
    }

    private void printSeries(SeriesModel s) {
        System.out.println("SERIES ID: " + s.SeriesId);
        System.out.println("SERIES NAME: " + s.SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
    }

    public void addSeries(SeriesModel s) { seriesList.add(s); }

    public boolean isValidAge(String raw) {
        if (raw == null || !raw.matches("\\d+")) return false;
        int v = Integer.parseInt(raw);
        return v >= 2 && v <= 18;
    }

    public SeriesModel searchById(String id) { return findById(id); }

    public boolean updateSeries(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel s = findById(id);
        if (s == null || !isValidAge(newAge)) return false;
        s.SeriesName = newName;
        s.SeriesAge = newAge;
        s.SeriesNumberOfEpisodes = newEpisodes;
        return true;
    }

    public boolean deleteSeriesById(String id) {
        SeriesModel s = findById(id);
        if (s == null) return false;
        return seriesList.remove(s);
    }
}