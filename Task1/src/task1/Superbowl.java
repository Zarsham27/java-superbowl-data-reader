package task1;

/**
 * The Superbowl class represents a single NFL Superbowl event.
 * 
 * Each object of this class stores all relevant information for one
 * Superbowl, such as the year, teams involved, score, MVP, and venue details.
 * 
 * This class acts as a domain model and is populated when the data file
 * is read at program startup.
 */
public class Superbowl {

    // Year the Superbowl was played
    private final int year;

    // Calendar date the Superbowl took place
    private final String date;

    // Superbowl number in Roman numerals (e.g., I, XLV, LVIII)
    private final String superbowlNumber;

    // Name of the winning team
    private final String winnerTeam;

    // Points scored by the winning team
    private final int winnerPoints;

    // Name of the losing team
    private final String losingTeam;

    // Points scored by the losing team
    private final int loserPoints;

    // Most Valuable Player (MVP) of the game
    private final String mvp;

    // Stadium where the Superbowl was played
    private final String stadium;

    // City in which the Superbowl took place
    private final String city;

    // U.S. state in which the Superbowl took place
    private final String state;

    /**
     * Constructs a Superbowl object with all required data fields.
     * 
     * This constructor is used when parsing each line of the data file
     * and converting it into a Superbowl domain object.
     */
    public Superbowl(int year, String date, String roman,
                     String winner, int winnerPoints,
                     String loser, int loserPoints,
                     String mvp, String stadium,
                     String city, String state) {

        this.year = year;
        this.date = date;
        this.superbowlNumber = roman;
        this.winnerTeam = winner;
        this.winnerPoints = winnerPoints;
        this.losingTeam = loser;
        this.loserPoints = loserPoints;
        this.mvp = mvp;
        this.stadium = stadium;
        this.city = city;
        this.state = state;
    }

    // Getter methods provide read-only access to class fields

    public int getYear() {
        return year;
    }

    public String getDate() {
        return date;
    }

    public String getSuperbowlNumber() {
        return superbowlNumber;
    }

    public String getWinnerTeam() {
        return winnerTeam;
    }

    public int getWinnerPoints() {
        return winnerPoints;
    }

    public String getLosingTeam() {
        return losingTeam;
    }

    public int getLoserPoints() {
        return loserPoints;
    }

    public String getMvp() {
        return mvp;
    }

    public String getStadium() {
        return stadium;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    /**
     * Formats and returns a neatly structured String representation
     * of the Superbowl object.
     * 
     * This method is used when displaying full Superbowl details
     * (e.g., in the "Select year" menu option).
     * 
     * A StringBuilder is used to efficiently construct the output,
     * as required by the coursework specification.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("------------------------------------------------------------------------------------------\n");
        sb.append("|\n");
        sb.append("| Superbowl ").append(superbowlNumber).append("\n");
        sb.append("| Venue: ").append(stadium)
          .append(" in ").append(city)
          .append(", ").append(state).append("\n");
        sb.append("| The ").append(winnerTeam)
          .append(" beat the ").append(losingTeam)
          .append(" by ").append(winnerPoints)
          .append(" points to ").append(loserPoints)
          .append(" points\n");
        sb.append("| The most valuable player award went to ")
          .append(mvp).append("\n");
        sb.append("|\n");
        sb.append("------------------------------------------------------------------------------------------\n");

        return sb.toString();
    }
}