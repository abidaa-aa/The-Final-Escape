package finalescape.model;

/**
 * Room 1: solve a riddle to find the key.
 */
public class LibraryRoom extends Room {

    public LibraryRoom() {
        super("Room 1: The Forgotten Library",
                "Dust floats in the moonlight. Towering shelves lean over you, "
                        + "and the only door is locked. On a dusty desk lies a "
                        + "note, and under it a small empty box with a keyhole-shaped dent.");
    }

    @Override
    public String getQuestion() {
        return "The note says:\n\n\"I speak without a mouth and hear without ears. "
                + "I have no body, but I come alive with wind. What am I?\"";
    }

    @Override
    public String getThemeColor() {
        return "#d4a24c";
    }

    @Override
    public String getHint() {
        return "You can shout it in a canyon and it shouts back.";
    }

    @Override
    protected boolean isCorrect(String cleanAnswer, Player player) {
        return cleanAnswer.contains("echo");   // accepts "echo", "an echo", "the echo"
    }

    @Override
    protected void giveReward(Player player) {
        player.addClue("Brass Key (engraved: 3)", 3);
    }

    @Override
    public String getSuccessMessage() {
        return "Correct! The box clicks open. Inside is a Brass Key with the number 3 engraved on it. "
                + "The library door creaks open.";
    }
}
