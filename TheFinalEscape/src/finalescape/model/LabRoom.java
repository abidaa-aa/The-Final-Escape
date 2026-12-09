package finalescape.model;

/**
 * Room 2: a math puzzle.
 */
public class LabRoom extends Room {

    public LabRoom() {
        super("Room 2: The Secret Laboratory",
                "Bubbling tubes glow green. A heavy vault door blocks the way, "
                        + "its screen showing a riddle of numbers.");
    }

    @Override
    public String getQuestion() {
        return "The screen reads:\n\n\"I am a number. Double me, then add 4, "
                + "and the result is 20. What number am I?\"";
    }

    @Override
    public String getThemeColor() {
        return "#4ecca3";
    }

    @Override
    public String getHint() {
        return "Work backwards: subtract 4 from 20, then divide by 2.";
    }

    @Override
    protected boolean isCorrect(String cleanAnswer, Player player) {
        return cleanAnswer.equals("8");
    }

    @Override
    protected void giveReward(Player player) {
        player.addClue("Formula Card (number: 8)", 8);
    }

    @Override
    public String getSuccessMessage() {
        return "Correct! The vault hisses open and a Formula Card slides out. "
                + "It shows the number 8. Ahead is the final chamber.";
    }
}
