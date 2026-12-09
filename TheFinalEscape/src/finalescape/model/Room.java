package finalescape.model;

/**
 * Parent class of all rooms (Chapter 8: Inheritance, Abstract classes).
 * Each room type overrides the abstract methods in its own way: that is
 * POLYMORPHISM. The Game only talks to "Room", never to a specific room.
 */
public abstract class Room implements Hintable {

    // Static variable (Chapter 7): shared by ALL rooms
    private static int roomsSolved = 0;

    private final String title;
    private final String story;
    private boolean solved = false;

    protected Room(String title, String story) {
        this.title = title;
        this.story = story;
    }

    // ---- static methods ----
    public static int getRoomsSolved() {
        return roomsSolved;
    }

    public static void resetProgress() {
        roomsSolved = 0;
    }

    public static String clean(String text) {
        return text.trim().toLowerCase();
    }

    // ---- each room must provide these (polymorphism) ----
    public abstract String getQuestion();

    public abstract String getThemeColor();       // e.g. "#c9a227"

    public abstract String getSuccessMessage();

    protected abstract boolean isCorrect(String cleanAnswer, Player player);

    protected abstract void giveReward(Player player);

    /**
     * The player object is PASSED to this method (passing objects to methods).
     * Returns true if the answer was right.
     */
    public final boolean attempt(String answer, Player player) throws InvalidAnswerException {
        if (answer == null || answer.trim().isEmpty()) {
            throw new InvalidAnswerException("Please type an answer first.");
        }
        if (isCorrect(clean(answer), player)) {
            solved = true;
            roomsSolved++;
            giveReward(player);
            return true;
        }
        player.addWrongAttempt();
        return false;
    }

    public String getTitle() {
        return title;
    }

    public String getStory() {
        return story;
    }

    public boolean isSolved() {
        return solved;
    }
}
