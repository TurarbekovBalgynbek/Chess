package chess;

import java.util.List;

public class King extends Piece {

    private static final long serialVersionUID = 1L;

    private static final int[][] DIRECTIONS = {
        {-1, -1}, {-1, 0}, {-1, 1},
        {0, -1}, {0, 1},
        {1, -1}, {1, 0}, {1, 1}
    };

    public King(PieceColor color) {
        super(color);
    }

    @Override
    public PieceType getType() {
        return PieceType.KING;
    }

    @Override
    public String getSymbol() {
        return getColor() == PieceColor.WHITE ? "♔" : "♚";
    }

    @Override
    public Piece copy() {
        King p = new King(getColor());
        p.setMoved(hasMoved());
        return p;
    }

    @Override
    public List<Move> generateMoves(
            Board board, int row, int col) {
        return stepMoves(board, row, col, DIRECTIONS);
    }
}
