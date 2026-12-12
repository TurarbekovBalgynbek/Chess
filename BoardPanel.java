package chess;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BoardPanel extends JPanel {

    private final JButton[][] buttons = new JButton[8][8];

    private final Color lightSquare = new Color(240, 217, 181);
    private final Color darkSquare = new Color(181, 136, 99);
    private final Color selectedColor = new Color(246, 246, 105);
    private final Color legalColor = new Color(120, 190, 100);

    private int selectedRow = -1;
    private int selectedCol = -1;

    private List<Move> selectedMoves = new ArrayList<>();

    private GameController controller;
    private ChessFrame frame;

    public BoardPanel(GameController controller, ChessFrame frame) {
        this.controller = controller;
        this.frame = frame;

        setLayout(new GridLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        createBoard();
        refreshBoard();
    }

    private void createBoard() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                final int row = r;
                final int col = c;

                JButton button = new JButton();
                button.setFont(new Font("Serif", Font.PLAIN, 42));
                button.setFocusPainted(false);
                button.setBorderPainted(false);
                button.setOpaque(true);

                button.addActionListener(
                        e -> handleClick(row, col));

                buttons[r][c] = button;
                add(button);
            }
        }
    }

    private void handleClick(int row, int col) {
        Board board = controller.getBoard();

        if (board.isGameOver()) {
            return;
        }

        Piece piece = board.getPiece(row, col);

        if (selectedRow == -1) {
            selectPiece(row, col, piece);
            return;
        }

        if (selectedRow == row && selectedCol == col) {
            clearSelection();
            refreshBoard();
            return;
        }

        if (piece != null
                && piece.getColor() == board.getCurrentTurn()) {
            selectPiece(row, col, piece);
            return;
        }

        Move chosen = null;

        for (Move move : selectedMoves) {
            if (move.getToRow() == row
                    && move.getToCol() == col) {
                chosen = move;
                break;
            }
        }

        if (chosen != null) {
            try {
                if (chosen.getPromotion() != null) {
                    chosen = new Move(
                            chosen.getFromRow(),
                            chosen.getFromCol(),
                            chosen.getToRow(),
                            chosen.getToCol(),
                            frame.choosePromotion());
                }

                controller.move(chosen);

            } catch (InvalidMoveException ex) {
                JOptionPane.showMessageDialog(
                        frame, ex.getMessage());
            }
        }

        clearSelection();
        frame.refreshGame();
    }

    private void selectPiece(
            int row, int col, Piece piece) {

        if (piece == null
                || piece.getColor()
                != controller.getBoard().getCurrentTurn()) {
            return;
        }

        selectedRow = row;
        selectedCol = col;

        selectedMoves =
                controller.getBoard().getLegalMoves(row, col);

        refreshBoard();
    }

    private void clearSelection() {
        selectedRow = -1;
        selectedCol = -1;
        selectedMoves.clear();
    }

    public void clearAndRefresh() {
        clearSelection();
        refreshBoard();
    }

    public void refreshBoard() {
        Board board = controller.getBoard();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                JButton button = buttons[r][c];
                Piece piece = board.getPiece(r, c);

                button.setText(
                        piece == null ? "" : piece.getSymbol());

                button.setBackground(
                        (r + c) % 2 == 0
                                ? lightSquare : darkSquare);

                if (r == selectedRow && c == selectedCol) {
                    button.setBackground(selectedColor);
                }

                for (Move move : selectedMoves) {
                    if (move.getToRow() == r
                            && move.getToCol() == c) {
                        button.setBackground(legalColor);
                    }
                }
            }
        }
    }
}
