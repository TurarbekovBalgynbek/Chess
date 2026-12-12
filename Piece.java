package chess;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Piece implements Serializable {

    private static final long serialVersionUID = 1L;

    private final PieceColor color;
    private boolean moved;

    public Piece(PieceColor color) {
        this.color = color;
        this.moved = false;
    }

    public PieceColor getColor() {
        return color;
    }

    public boolean hasMoved() {
        return moved;
    }

    public void setMoved(boolean moved) {
        this.moved = moved;
    }

    public abstract PieceType getType();

    public abstract String getSymbol();

    public abstract Piece copy();

    public abstract List<Move> generateMoves(
            Board board, int row, int col);

    protected List<Move> slidingMoves(
            Board board, int row, int col, int[][] directions) {

        List<Move> moves = new ArrayList<>();

        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];

            while (Board.inside(r, c)) {
                Piece target = board.getPiece(r, c);

                if (target == null) {
                    moves.add(new Move(row, col, r, c));
                } else {
                    if (target.getColor() != color
                            && target.getType() != PieceType.KING) {
                        moves.add(new Move(row, col, r, c));
                    }
                    break;
                }

                r += direction[0];
                c += direction[1];
            }
        }

        return moves;
    }

    protected List<Move> stepMoves(
            Board board, int row, int col, int[][] directions) {

        List<Move> moves = new ArrayList<>();

        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];

            if (!Board.inside(r, c)) {
                continue;
            }

            Piece target = board.getPiece(r, c);

            if (target == null ||
                    (target.getColor() != color
                    && target.getType() != PieceType.KING)) {
                moves.add(new Move(row, col, r, c));
            }
        }

        return moves;
    }
}
