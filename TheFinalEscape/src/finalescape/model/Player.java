package finalescape.model;

/**
 * Stores the player's name, collected clues, mistakes and hints.
 */
public class Player {
    private final String name;
    private final String[] clueNames = new String[2];   // arrays (Chapter 3)
    private final int[] clueNumbers = new int[2];
    private int clueCount = 0;
    private int wrongAttempts = 0;
    private int hintsUsed = 0;

    public Player(String name) {
        // "this" separates the field from the parameter (this keyword)
        if (name == null || name.trim().isEmpty()) {
            this.name = "Explorer";
        } else {
            this.name = name.trim();
        }
    }

    /** Returns "this" so calls can be chained: player.addClue(...).addClue(...) */
    public Player addClue(String clueName, int number) {
        clueNames[clueCount] = clueName;
        clueNumbers[clueCount] = number;
        clueCount++;
        return this;
    }

    public int getClueCount() {
        return clueCount;
    }

    public String getClueName(int index) {
        return clueNames[index];
    }

    public int getClueNumber(int index) {
        return clueNumbers[index];
    }

    public void addWrongAttempt() {
        wrongAttempts++;
    }

    public void addHint() {
        hintsUsed++;
    }

    public int getWrongAttempts() {
        return wrongAttempts;
    }

    public int getHintsUsed() {
        return hintsUsed;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return Math.max(0, 100 - wrongAttempts * 5 - hintsUsed * 10);
    }

    /** Static method (Chapter 7): works without a Player object. */
    public static String rankFor(int score) {
        if (score >= 90) {
            return "Master Escapist";
        } else if (score >= 70) {
            return "Clever Explorer";
        } else if (score >= 40) {
            return "Lucky Survivor";
        }
        return "Barely Made It";
    }
}
