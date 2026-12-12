package chess;

import java.util.List;

public class Bishop extends Piece {

    private static final long serialVersionUID = 1L;

    private static final int[][] DIRECTIONS = {
        {-1, -1}, {-1, 1},
        {1, -1}, {1, 1}
    };

    public Bishop(PieceColor color) {
        super(color);
    }

    @Override
    public PieceType getType() {
        return PieceType.BISHOP;
    }

    @Override
    public String getSymbol() {
        return getColor() == PieceColor.WHITE ? "♗" : "♝";
    }

    @Override
    public Piece copy() {
        Bishop p = new Bishop(getColor());
        p.setMoved(hasMoved());
        return p;
    }

    @Override
    public List<Move> generateMoves(
            Board board, int row, int col) {
        return slidingMoves(board, row, col, DIRECTIONS);
    }
}
