package task1;

// Import statements required for file reading, collections, sorting and user input
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Main class for Task 1.
 * This class controls program execution, loads data from the file,
 * displays menus, and handles user interaction.
 */
public class Main {

    // Collection used to store all Superbowl objects loaded from the file
    private static final ArrayList<Superbowl> list = new ArrayList<>();

    /**
     * Program entry point.
     * Loads the data file once, then starts the menu loop.
     * @param args
     */
    public static void main(String[] args) {
        loadFile();
        menu();
    }

    // -------------------------------------------------------------
    // MENU
    // -------------------------------------------------------------

    /**
     * Displays the main menu and processes user choices.
     * The menu runs continuously until the user selects Exit (0).
     */
    private static void menu() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("-----------------------");
            System.out.println("NFL Superbowls menu");
            System.out.println("-----------------------");
            System.out.println("List .................1");
            System.out.println("Select ...............2");
            System.out.println("Search................3");
            System.out.println("Exit..................0");
            System.out.println("-----------------------");
            System.out.print("Enter choice:> ");

            choice = Integer.parseInt(sc.nextLine());

            // Perform action based on user selection
            switch (choice) {
                case 1:
                    optionList();
                    break;
                case 2:
                    optionSelect();
                    break;
                case 3:
                    optionSearch();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // -------------------------------------------------------------
    // OPTION 1 – LIST SUPERBOWLS
    // -------------------------------------------------------------

    /**
     * Lists Superbowl contenders within a user-specified year range.
     * Displays year, Superbowl number, champions, and runners-up
     * in a neatly formatted table.
     */
    private static void optionList() {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter start year > ");
        int start = Integer.parseInt(sc.nextLine());

        System.out.print("\nEnter end year > ");
        int end = Integer.parseInt(sc.nextLine());

        // Print table header
        System.out.println("\n" + repeat("-", 82));
        System.out.printf("| %-6s | %-13s | %-25s | %-25s |\n",
                "Year", "Superbowl No.", "Champions", "Runners-up");
        System.out.println(repeat("-", 82));

        // Filter, sort, and display the Superbowl records
        list.stream()
                .filter(sb -> sb.getYear() >= start && sb.getYear() <= end)
                .sorted(Comparator.comparingInt(Superbowl::getYear))
                .forEach(sb -> System.out.printf(
                        "| %-6d | %-13s | %-25s | %-25s |\n",
                        sb.getYear(),
                        sb.getSuperbowlNumber(),
                        sb.getWinnerTeam(),
                        sb.getLosingTeam()
                ));

        System.out.println(repeat("-", 82) + "\n");
    }

    // -------------------------------------------------------------
    // OPTION 2 – SELECT YEAR (FULL DETAILS)
    // -------------------------------------------------------------

    /**
     * Displays full details for a specific Superbowl year,
     * including venue, score, and MVP.
     * Uses centred formatting for neat console output.
     */
    private static void optionSelect() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter championship year > ");
        int year = Integer.parseInt(sc.nextLine());

        Superbowl found = null;

        // Search for the Superbowl matching the entered year
        for (Superbowl sb : list) {
            if (sb.getYear() == year) {
                found = sb;
                break;
            }
        }

        // Handle case where no Superbowl is found
        if (found == null) {
            System.out.println("No Superbowl found for that year.\n");
            return;
        }

        // Print formatted Superbowl details
        System.out.println(repeat("-", 90));
        System.out.println("|" + repeat(" ", 88) + "|");

        System.out.printf("| %s |\n", center("Superbowl " + found.getSuperbowlNumber(), 86));
        System.out.printf("| %s |\n", center("Venue: " + found.getStadium() + " in " +
                found.getCity() + ", " + found.getState(), 86));

        System.out.printf("| %s |\n", center(
                "The " + found.getWinnerTeam() + " beat the " + found.getLosingTeam()
                        + " by " + found.getWinnerPoints() + " points to " + found.getLoserPoints() + " points",
                86));

        System.out.printf("| %s |\n", center(
                "The most valuable player award went to " + found.getMvp(),
                86));

        System.out.println("|" + repeat(" ", 88) + "|");
        System.out.println(repeat("-", 90));
        System.out.println();
    }

    /**
     * Utility method to centre-align text within a fixed width.
     */
    private static String center(String text, int width) {
        if (text.length() >= width) return text;
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }

    // -------------------------------------------------------------
    // OPTION 3 – SEARCH
    // -------------------------------------------------------------

    /**
     * Displays the search sub-menu and allows searching
     * either by team name or by U.S. state.
     */
    private static void optionSearch() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("-----------------------");
            System.out.println("Search superbowls by:");
            System.out.println("-----------------------");
            System.out.println("Team .................1");
            System.out.println("State.................2");
            System.out.println("Main menu.............0");
            System.out.println("-----------------------");
            System.out.print("Enter choice:> ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    searchTeam();
                    break;
                case 2:
                    searchState();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // -------------------------------------------------------------
    // SEARCH TEAM
    // -------------------------------------------------------------

    /**
     * Searches Superbowl by NFL team name.
     * Displays number of appearances and whether the team
     * was a winner or runner-up.
     */
    private static void searchTeam() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter team name > ");
        String term = sc.nextLine().toLowerCase();

        ArrayList<String> appearances = new ArrayList<>();

        // Collect appearances for winning or losing teams
        for (Superbowl sb : list) {
            if (sb.getWinnerTeam().toLowerCase().contains(term)) {
                appearances.add(sb.getYear() + " (" + sb.getSuperbowlNumber() + "), Winner");
            } else if (sb.getLosingTeam().toLowerCase().contains(term)) {
                appearances.add(sb.getYear() + " (" + sb.getSuperbowlNumber() + "), Runner-up");
            }
        }

        if (appearances.isEmpty()) {
            System.out.println("No results found.\n");
            return;
        }

        // Sort appearances by year
        appearances.sort((a, b) -> {
            int yearA = Integer.parseInt(a.substring(0, 4));
            int yearB = Integer.parseInt(b.substring(0, 4));
            return yearA - yearB;
        });

        // Print results table
        System.out.println(repeat("-", 80));
        System.out.printf("| %-25s | %-15s | %-30s |\n",
                "Team", "No. appearances", "Details");
        System.out.println(repeat("-", 80));

        System.out.printf("| %-25s | %-15d | %-30s |\n",
                appearances.get(0).split(" ")[0],
                appearances.size(),
                appearances.get(0));

        for (int i = 1; i < appearances.size(); i++) {
            System.out.printf("| %-25s | %-15s | %-30s |\n",
                    "", "", appearances.get(i));
        }

        System.out.println(repeat("-", 80) + "\n");
    }

    // -------------------------------------------------------------
    // SEARCH STATE
    // -------------------------------------------------------------

    /**
     * Searches Superbowls by U.S. state.
     * Displays a list of Superbowls held in that state,
     * ordered by year.
     */
    private static void searchState() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter search term for U.S. state (e.g., Florida) > ");
        String term = sc.nextLine().toLowerCase();

        System.out.println(repeat("-", 78));
        System.out.printf("| %-12s | %-15s | %-41s |\n", "State", "Superbowl", "City & Stadium");
        System.out.println(repeat("-", 78));

        boolean first = true;
        boolean foundAny = false;

        // Display matching Superbowls
        for (Superbowl sb : list) {
            if (sb.getState().toLowerCase().contains(term)) {

                String stateLabel = first ? sb.getState() : "";
                first = false;
                foundAny = true;

                String superbowlCol = sb.getSuperbowlNumber() + " (" + sb.getYear() + ")";
                String cityStadiumCol = sb.getCity() + ", " + sb.getStadium();

                System.out.printf("| %-12s | %-15s | %-41s |\n",
                        stateLabel,
                        superbowlCol,
                        cityStadiumCol);
            }
        }

        if (!foundAny) {
            System.out.println("No Superbowls found for that state.");
        }

        System.out.println(repeat("-", 78));
    }

    // -------------------------------------------------------------
    // FILE LOADING
    // -------------------------------------------------------------

    /**
     * Loads Superbowl data from the file "superbowls.txt".
     * The file is read once at program start and stored in memory.
     */
    private static void loadFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("superbowls.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {

                // Split line into individual data fields
                String[] p = line.split("\\|");

                Superbowl sb = new Superbowl(
                        Integer.parseInt(p[0].substring(0, 4)),
                        p[0].substring(5).replace("(", "").replace(")", "").trim(),
                        p[1].trim(),
                        p[2].trim(),
                        Integer.parseInt(p[3].trim()),
                        p[4].trim(),
                        Integer.parseInt(p[5].trim()),
                        p[6].trim(),
                        p[7].trim(),
                        p[8].trim(),
                        p[9].trim()
                );

                list.add(sb);
            }

        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------
    // UTILITY – REPEAT CHARACTER
    // -------------------------------------------------------------

    /**
     * Utility method to repeat a string a given number of times.
     * Used for creating table borders.
     */
    private static String repeat(String s, int count) {
        return new String(new char[count]).replace("\0", s);
    }
}