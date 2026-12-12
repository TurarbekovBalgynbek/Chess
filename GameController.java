package chess;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class GameController implements Serializable {

    private static final long serialVersionUID = 1L;

    private Board board;
    private Stack<Board> undoStack;
    private List<String> moveHistory;

    public GameController() {
        board = new Board();
        undoStack = new Stack<>();
        moveHistory = new ArrayList<>();
    }

    public Board getBoard() {
        return board;
    }

    public List<String> getMoveHistory() {
        return Collections.unmodifiableList(moveHistory);
    }

    public void move(Move move) throws InvalidMoveException {
        if (!board.isLegalMove(move)) {
            throw new InvalidMoveException("Illegal move.");
        }

        undoStack.push(board.copy());

        moveHistory.add(
                board.getCurrentTurn() + ": " + move);

        board.makeMove(move);
    }

    public void undo() {
        if (!undoStack.empty()) {
            board = undoStack.pop();

            if (!moveHistory.isEmpty()) {
                moveHistory.remove(moveHistory.size() - 1);
            }
        }
    }

    public void newGame() {
        board = new Board();
        undoStack.clear();
        moveHistory.clear();
    }

    public void restore(
            Board board,
            List<String> history,
            Stack<Board> undo) {

        if (board == null || history == null || undo == null) {
            throw new IllegalArgumentException(
                    "Invalid game data.");
        }

        this.board = board;
        this.moveHistory = new ArrayList<>(history);
        this.undoStack = new Stack<>();
        this.undoStack.addAll(undo);
    }

    public Stack<Board> getUndoStackCopy() {
        Stack<Board> copy = new Stack<>();
        copy.addAll(undoStack);
        return copy;
    }
}
