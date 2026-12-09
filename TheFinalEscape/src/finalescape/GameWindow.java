package finalescape.ui;

import finalescape.model.Game;
import finalescape.model.InvalidAnswerException;
import finalescape.model.Player;
import finalescape.model.Room;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * The window. It has three screens: Start, Game and End (CardLayout).
 */
public class GameWindow extends JFrame {

    private static final Color BG = new Color(0x12, 0x15, 0x1F);
    private static final Color PANEL = new Color(0x1B, 0x20, 0x30);
    private static final Color TEXT = new Color(0xE8, 0xE8, 0xF0);
    private static final Color MUTED = new Color(0x9A, 0xA0, 0xB5);
    private static final Color GOLD = new Color(0xD4, 0xA2, 0x4C);

    private static final String START = "start";
    private static final String PLAY = "play";
    private static final String END = "end";

    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);

    // start screen
    private final JTextField nameField = new JTextField(14);

    // game screen
    private final JLabel roomTitle = new JLabel();
    private final JLabel progress = new JLabel();
    private final JTextArea storyArea = makeTextArea();
    private final JTextArea questionArea = makeTextArea();
    private final JTextField answerField = new JTextField();
    private final JLabel feedback = new JLabel(" ");
    private final JTextArea clueBook = makeTextArea();
    private final JButton submitButton = makeButton("Submit", GOLD);
    private final JButton hintButton = makeButton("Hint (-10)", new Color(0x3A, 0x41, 0x5C));
    private final JPanel accentBar = new JPanel();

    // end screen
    private final JLabel endTitle = new JLabel("", SwingConstants.CENTER);
    private final JTextArea endStats = makeTextArea();

    private Game game;
    private boolean roomSolved = false;

    public GameWindow() {
        setTitle("The Final Escape");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(820, 580));
        setLocationRelativeTo(null);

        root.setBackground(BG);
        root.add(buildStartPanel(), START);
        root.add(buildGamePanel(), PLAY);
        root.add(buildEndPanel(), END);
        setContentPane(root);
        cards.show(root, START);
    }

    // ------------------------------------------------------------ screens

    private JPanel buildStartPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG);

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setOpaque(false);

        JLabel title = new JLabel("THE FINAL ESCAPE");
        title.setFont(new Font("Georgia", Font.BOLD, 46));
        title.setForeground(GOLD);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Three rooms. Three puzzles. One way out.");
        subtitle.setFont(new Font("Georgia", Font.ITALIC, 18));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(CENTER_ALIGNMENT);

        JLabel prompt = new JLabel("What is your name?");
        prompt.setForeground(TEXT);
        prompt.setFont(new Font("SansSerif", Font.PLAIN, 14));
        prompt.setAlignmentX(CENTER_ALIGNMENT);

        styleField(nameField);
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setMaximumSize(new Dimension(260, 38));
        nameField.addActionListener(e -> startGame());

        JButton start = makeButton("Start Escape", GOLD);
        start.setAlignmentX(CENTER_ALIGNMENT);
        start.addActionListener(e -> startGame());

        box.add(title);
        box.add(Box.createVerticalStrut(8));
        box.add(subtitle);
        box.add(Box.createVerticalStrut(50));
        box.add(prompt);
        box.add(Box.createVerticalStrut(10));
        box.add(nameField);
        box.add(Box.createVerticalStrut(22));
        box.add(start);

        panel.add(box);
        return panel;
    }

    private JPanel buildGamePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);

        // header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL);
        header.setBorder(new EmptyBorder(14, 22, 14, 22));
        roomTitle.setFont(new Font("Georgia", Font.BOLD, 24));
        progress.setForeground(MUTED);
        progress.setFont(new Font("SansSerif", Font.PLAIN, 14));
        header.add(roomTitle, BorderLayout.WEST);
        header.add(progress, BorderLayout.EAST);

        accentBar.setPreferredSize(new Dimension(0, 4));
        JPanel top = new JPanel(new BorderLayout());
        top.add(header, BorderLayout.CENTER);
        top.add(accentBar, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        // center: story + puzzle + answer
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(BG);
        center.setBorder(new EmptyBorder(18, 22, 18, 12));

        storyArea.setFont(new Font("Georgia", Font.PLAIN, 17));
        storyArea.setForeground(TEXT);
        storyArea.setBackground(BG);

        questionArea.setFont(new Font("Georgia", Font.ITALIC, 17));
        questionArea.setForeground(TEXT);
        questionArea.setBackground(PANEL);
        questionArea.setBorder(new EmptyBorder(16, 18, 16, 18));
        JPanel questionBox = new JPanel(new BorderLayout());
        questionBox.setBorder(new LineBorder(new Color(0x2C, 0x33, 0x4A), 1, true));
        questionBox.add(questionArea, BorderLayout.CENTER);

        styleField(answerField);
        answerField.setFont(new Font("SansSerif", Font.PLAIN, 17));
        answerField.addActionListener(e -> onSubmit());
        submitButton.addActionListener(e -> onSubmit());
        hintButton.addActionListener(e -> onHint());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(hintButton);
        buttons.add(submitButton);

        JPanel answerRow = new JPanel(new BorderLayout(10, 0));
        answerRow.setOpaque(false);
        answerRow.add(answerField, BorderLayout.CENTER);
        answerRow.add(buttons, BorderLayout.EAST);
        answerRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        feedback.setFont(new Font("SansSerif", Font.BOLD, 14));
        feedback.setForeground(MUTED);

        center.add(storyArea);
        center.add(Box.createVerticalStrut(14));
        center.add(questionBox);
        center.add(Box.createVerticalStrut(16));
        center.add(answerRow);
        center.add(Box.createVerticalStrut(12));
        center.add(feedback);
        panel.add(center, BorderLayout.CENTER);

        // right: clue book
        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(PANEL);
        side.setBorder(new EmptyBorder(18, 16, 18, 16));
        side.setPreferredSize(new Dimension(230, 0));
        JLabel sideTitle = new JLabel("CLUE BOOK");
        sideTitle.setForeground(GOLD);
        sideTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        sideTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        clueBook.setFont(new Font("SansSerif", Font.PLAIN, 14));
        clueBook.setForeground(TEXT);
        clueBook.setBackground(PANEL);
        side.add(sideTitle, BorderLayout.NORTH);
        side.add(clueBook, BorderLayout.CENTER);
        panel.add(side, BorderLayout.EAST);

        return panel;
    }

    private JPanel buildEndPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG);

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setOpaque(false);

        endTitle.setFont(new Font("Georgia", Font.BOLD, 40));
        endTitle.setForeground(GOLD);
        endTitle.setAlignmentX(CENTER_ALIGNMENT);

        endStats.setFont(new Font("Georgia", Font.PLAIN, 18));
        endStats.setForeground(TEXT);
        endStats.setBackground(BG);
        endStats.setAlignmentX(CENTER_ALIGNMENT);
        endStats.setMaximumSize(new Dimension(420, 150));

        JButton again = makeButton("Play Again", GOLD);
        again.setAlignmentX(CENTER_ALIGNMENT);
        again.addActionListener(e -> {
            nameField.setText("");
            cards.show(root, START);
        });

        box.add(endTitle);
        box.add(Box.createVerticalStrut(24));
        box.add(endStats);
        box.add(Box.createVerticalStrut(28));
        box.add(again);
        panel.add(box);
        return panel;
    }

    // ------------------------------------------------------------ actions

    private void startGame() {
        game = new Game(nameField.getText());
        cards.show(root, PLAY);
        loadRoom();
    }

    private void loadRoom() {
        Room room = game.getCurrentRoom();          // polymorphism: any Room type
        Color theme = Color.decode(room.getThemeColor());

        roomTitle.setText(room.getTitle());
        roomTitle.setForeground(theme);
        accentBar.setBackground(theme);
        submitButton.setBackground(theme);
        progress.setText("Room " + game.getRoomNumber() + " of " + game.getTotalRooms()
                + "   |   Score: " + game.getPlayer().getScore());

        storyArea.setText(room.getStory());
        questionArea.setText(room.getQuestion());
        answerField.setText("");
        answerField.setEnabled(true);
        hintButton.setEnabled(true);
        submitButton.setText("Submit");
        setFeedback("Type your answer and press Enter.", MUTED);
        roomSolved = false;
        refreshClueBook();
        answerField.requestFocusInWindow();
    }

    private void onSubmit() {
        // After solving a room, the same button moves us forward
        if (roomSolved) {
            if (game.isFinished()) {
                showEnd();
            } else {
                game.nextRoom();
                loadRoom();
            }
            return;
        }

        try {
            boolean correct = game.submit(answerField.getText());
            if (correct) {
                Room room = game.getCurrentRoom();
                setFeedback(room.getSuccessMessage(), new Color(0x4E, 0xCC, 0xA3));
                roomSolved = true;
                answerField.setEnabled(false);
                hintButton.setEnabled(false);
                submitButton.setText(game.isFinished() ? "Escape!" : "Next Room");
                refreshClueBook();
            } else {
                setFeedback("Wrong answer. Try again! (-5 points)", new Color(0xE9, 0x45, 0x60));
                answerField.selectAll();
            }
        } catch (InvalidAnswerException ex) {
            setFeedback(ex.getMessage(), new Color(0xE9, 0xA0, 0x45));
        }
        progress.setText("Room " + game.getRoomNumber() + " of " + game.getTotalRooms()
                + "   |   Score: " + game.getPlayer().getScore());
    }

    private void onHint() {
        game.getPlayer().addHint();
        setFeedback("Hint: " + game.getCurrentRoom().getHint(), new Color(0xE9, 0xC4, 0x6A));
        progress.setText("Room " + game.getRoomNumber() + " of " + game.getTotalRooms()
                + "   |   Score: " + game.getPlayer().getScore());
    }

    private void showEnd() {
        Player p = game.getPlayer();
        endTitle.setText("YOU ESCAPED!");
        endStats.setText("Well done, " + p.getName() + "!\n\n"
                + "Rooms solved: " + Room.getRoomsSolved() + " / " + game.getTotalRooms() + "\n"
                + "Wrong answers: " + p.getWrongAttempts() + "\n"
                + "Hints used: " + p.getHintsUsed() + "\n"
                + "Final score: " + p.getScore() + " / 100\n"
                + "Rank: " + Player.rankFor(p.getScore()));
        cards.show(root, END);
    }

    private void refreshClueBook() {
        Player p = game.getPlayer();
        if (p.getClueCount() == 0) {
            clueBook.setText("No clues yet.\n\nSolve a room to collect one.");
            return;
        }
        String text = "";
        for (int i = 0; i < p.getClueCount(); i++) {
            text += (i + 1) + ". " + p.getClueName(i) + "\n\n";
        }
        clueBook.setText(text);
    }

    private void setFeedback(String message, Color color) {
        feedback.setForeground(color);
        feedback.setText("<html><body style='width:480px'>" + message + "</body></html>");
    }

    // ------------------------------------------------------------ style helpers

    private static JTextArea makeTextArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFocusable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setOpaque(true);
        return area;
    }

    private static JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setBorder(new EmptyBorder(10, 22, 10, 22));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private static void styleField(JTextField field) {
        field.setBackground(new Color(0x24, 0x2A, 0x3F));
        field.setForeground(TEXT);
        field.setCaretColor(TEXT);
        field.setFont(new Font("SansSerif", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(0x3A, 0x41, 0x5C), 1, true),
                new EmptyBorder(8, 12, 8, 12)));
    }
}
