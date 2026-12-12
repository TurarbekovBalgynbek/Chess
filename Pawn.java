package chess;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {

    private static final long serialVersionUID = 1L;

    public Pawn(PieceColor color) {
        super(color);
    }

    @Override
    public PieceType getType() {
        return PieceType.PAWN;
    }

    @Override
    public String getSymbol() {
        return getColor() == PieceColor.WHITE ? "♙" : "♟";
    }

    @Override
    public Piece copy() {
        Pawn p = new Pawn(getColor());
        p.setMoved(hasMoved());
        return p;
    }

    @Override
    public List<Move> generateMoves(
            Board board, int row, int col) {

        List<Move> moves = new ArrayList<>();

        int direction = getColor() == PieceColor.WHITE ? -1 : 1;
        int startRow = getColor() == PieceColor.WHITE ? 6 : 1;

        int nextRow = row + direction;

        if (Board.inside(nextRow, col)
                && board.getPiece(nextRow, col) == null) {

            addPawnMove(moves, row, col, nextRow, col);

            int doubleRow = row + 2 * direction;

            if (row == startRow && !hasMoved()
                    && board.getPiece(doubleRow, col) == null) {
                moves.add(new Move(row, col, doubleRow, col));
            }
        }

        for (int dc : new int[]{-1, 1}) {
            int targetCol = col + dc;

            if (!Board.inside(nextRow, targetCol)) {
                continue;
            }

            Piece target = board.getPiece(nextRow, targetCol);

            if (target != null
                    && target.getColor() != getColor()
                    && target.getType() != PieceType.KING) {
                addPawnMove(moves, row, col, nextRow, targetCol);
            }

            if (board.getEnPassantRow() == nextRow
                    && board.getEnPassantCol() == targetCol
                    && target == null) {
                moves.add(new Move(row, col, nextRow, targetCol));
            }
        }

        return moves;
    }

    private void addPawnMove(
            List<Move> moves, int fr, int fc, int tr, int tc) {

        if (tr == 0 || tr == 7) {
            moves.add(new Move(
                    fr, fc, tr, tc, PieceType.QUEEN));
        } else {
            moves.add(new Move(fr, fc, tr, tc));
        }
    }
}
