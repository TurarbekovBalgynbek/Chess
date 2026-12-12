package chess;

import java.util.List;

public class Queen extends Piece {

    private static final long serialVersionUID = 1L;

    private static final int[][] DIRECTIONS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1},
        {-1, -1}, {-1, 1}, {1, -1}, {1, 1}
    };

    public Queen(PieceColor color) {
        super(color);
    }

    @Override
    public PieceType getType() {
        return PieceType.QUEEN;
    }

    @Override
    public String getSymbol() {
        return getColor() == PieceColor.WHITE ? "♕" : "♛";
    }

    @Override
    public Piece copy() {
        Queen p = new Queen(getColor());
        p.setMoved(hasMoved());
        return p;
    }

    @Override
    public List<Move> generateMoves(
            Board board, int row, int col) {
        return slidingMoves(board, row, col, DIRECTIONS);
    }
}
