package finalescape.model;

/**
 * Controls the flow of the game. Notice that the array holds Room objects
 * but the real objects are different subclasses (polymorphism).
 */
public class Game {
    private final Room[] rooms = {new LibraryRoom(), new LabRoom(), new FinalChamber()};
    private final Player player;
    private int currentIndex = 0;

    public Game(String playerName) {
        Room.resetProgress();                 // static method
        this.player = new Player(playerName);
    }

    public Room getCurrentRoom() {
        return rooms[currentIndex];
    }

    public Player getPlayer() {
        return player;
    }

    public int getRoomNumber() {
        return currentIndex + 1;
    }

    public int getTotalRooms() {
        return rooms.length;
    }

    /** Passes the player object into the room's attempt() method. */
    public boolean submit(String answer) throws InvalidAnswerException {
        return getCurrentRoom().attempt(answer, player);
    }

    public boolean isFinished() {
        return rooms[rooms.length - 1].isSolved();
    }

    public void nextRoom() {
        if (currentIndex < rooms.length - 1) {
            currentIndex++;
        }
    }
}
