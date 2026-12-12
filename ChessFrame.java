package chess;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ChessFrame extends JFrame {

    private final GameController controller;
    private final SaveManager saveManager;

    private final BoardPanel boardPanel;
    private final JLabel statusLabel;

    private final DefaultListModel<String> historyModel;
    private final JList<String> historyList;

    public ChessFrame() {
        controller = new GameController();
        saveManager = new SaveManager();

        setTitle("Chess OOP Project");
        setSize(900, 720);
        setMinimumSize(new Dimension(750, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 18));

        boardPanel = new BoardPanel(controller, this);

        historyModel = new DefaultListModel<>();
        historyList = new JList<>(historyModel);

        JPanel sidePanel = createSidePanel();

        add(statusLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);

        refreshGame();
    }

    private JPanel createSidePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setPreferredSize(new Dimension(200, 0));

        JLabel title = new JLabel(
                "Move History", SwingConstants.CENTER);

        panel.add(title, BorderLayout.NORTH);

        panel.add(
                new JScrollPane(historyList),
                BorderLayout.CENTER);

        JPanel controls = new JPanel(
                new GridLayout(4, 1, 5, 5));

        JButton newGameButton = new JButton("New Game");
        JButton undoButton = new JButton("Undo");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        newGameButton.addActionListener(e -> newGame());
        undoButton.addActionListener(e -> undoMove());
        saveButton.addActionListener(e -> saveGame());
        loadButton.addActionListener(e -> loadGame());

        controls.add(newGameButton);
        controls.add(undoButton);
        controls.add(saveButton);
        controls.add(loadButton);

        panel.add(controls, BorderLayout.SOUTH);

        return panel;
    }

    private void newGame() {
        controller.newGame();
        refreshGame();
    }

    private void undoMove() {
        controller.undo();
        refreshGame();
    }

    public PieceType choosePromotion() {
        String[] choices = {
            "Queen", "Rook", "Bishop", "Knight"
        };

        int choice = JOptionPane.showOptionDialog(
                this,
                "Choose a promotion piece:",
                "Pawn Promotion",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                choices,
                choices[0]);

        switch (choice) {
            case 1:
                return PieceType.ROOK;
            case 2:
                return PieceType.BISHOP;
            case 3:
                return PieceType.KNIGHT;
            default:
                return PieceType.QUEEN;
        }
    }

    public void refreshGame() {
        boardPanel.refreshBoard();

        Board board = controller.getBoard();

        statusLabel.setText(board.getStatusText());

        historyModel.clear();

        for (String move : controller.getMoveHistory()) {
            historyModel.addElement(move);
        }

        if (!historyModel.isEmpty()) {
            historyList.ensureIndexIsVisible(
                    historyModel.size() - 1);
        }
    }

    private void saveGame() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            try {
                File file = chooser.getSelectedFile();
                saveManager.save(controller, file);

                JOptionPane.showMessageDialog(
                        this, "Game saved successfully.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Save error: " + ex.getMessage());
            }
        }
    }

    private void loadGame() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            try {
                File file = chooser.getSelectedFile();
                saveManager.load(controller, file);

                boardPanel.clearAndRefresh();
                refreshGame();

                JOptionPane.showMessageDialog(
                        this, "Game loaded successfully.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Load error: " + ex.getMessage());
            }
        }
    }
}
