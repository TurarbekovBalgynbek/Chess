package chess;

import java.util.List;

public class Knight extends Piece {

    private static final long serialVersionUID = 1L;

    private static final int[][] DIRECTIONS = {
        {-2, -1}, {-2, 1},
        {-1, -2}, {-1, 2},
        {1, -2}, {1, 2},
        {2, -1}, {2, 1}
    };

    public Knight(PieceColor color) {
        super(color);
    }

    @Override
    public PieceType getType() {
        return PieceType.KNIGHT;
    }

    @Override
    public String getSymbol() {
        return getColor() == PieceColor.WHITE ? "♘" : "♞";
    }

    @Override
    public Piece copy() {
        Knight p = new Knight(getColor());
        p.setMoved(hasMoved());
        return p;
    }

    @Override
    public List<Move> generateMoves(
            Board board, int row, int col) {
        return stepMoves(board, row, col, DIRECTIONS);
    }
}
