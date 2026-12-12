package chess;

import java.io.Serializable;
import java.util.Objects;

public class Move implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int fromRow;
    private final int fromCol;
    private final int toRow;
    private final int toCol;
    private final PieceType promotion;

    public Move(int fromRow, int fromCol, int toRow, int toCol) {
        this(fromRow, fromCol, toRow, toCol, null);
    }

    public Move(int fromRow, int fromCol, int toRow, int toCol,
                PieceType promotion) {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
        this.promotion = promotion;
    }

    public int getFromRow() {
        return fromRow;
    }

    public int getFromCol() {
        return fromCol;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToCol() {
        return toCol;
    }

    public PieceType getPromotion() {
        return promotion;
    }

    public String toString() {
        return square(fromRow, fromCol) + "-"
                + square(toRow, toCol);
    }

    public static String square(int row, int col) {
        return "" + (char) ('a' + col) + (8 - row);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Move)) return false;

        Move other = (Move) obj;

        return fromRow == other.fromRow
                && fromCol == other.fromCol
                && toRow == other.toRow
                && toCol == other.toCol
                && promotion == other.promotion;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fromRow, fromCol, toRow, toCol, promotion);
    }
}
