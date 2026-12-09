package finalescape.model;

/**
 * Room 3: combine the clues from the first two rooms.
 */
public class FinalChamber extends Room {

    public FinalChamber() {
        super("Room 3: The Final Chamber",
                "A round stone room. At the far end, a huge door glows with a "
                        + "4-digit keypad. Daylight shines through the cracks.");
    }

    @Override
    public String getQuestion() {
        return "Engraved above the keypad:\n\n\"First the Library's number, then the "
                + "Laboratory's number, then add them together.\"\n\n"
                + "Enter the 4-digit code (check your Clue Book!).";
    }

    @Override
    public String getThemeColor() {
        return "#e94560";
    }

    @Override
    public String getHint() {
        return "Write the Library number, then the Lab number, then their sum. "
                + "For example, with 2 and 5 the code would be 2 5 7.";
    }

    @Override
    protected boolean isCorrect(String cleanAnswer, Player player) {
        if (player.getClueCount() < 2) {
            return false;
        }
        int first = player.getClueNumber(0);
        int second = player.getClueNumber(1);
        String expected = "" + first + second + (first + second);
        return cleanAnswer.replace(" ", "").equals(expected);
    }

    @Override
    protected void giveReward(Player player) {
        // No reward: escaping is the reward!
    }

    @Override
    public String getSuccessMessage() {
        return "CLICK! The great door swings open and sunlight floods in. YOU ESCAPED!";
    }
}
