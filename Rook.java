package chess;

import java.util.List;

public class Rook extends Piece {

    private static final long serialVersionUID = 1L;

    private static final int[][] DIRECTIONS = {
        {-1, 0}, {1, 0},
        {0, -1}, {0, 1}
    };

    public Rook(PieceColor color) {
        super(color);
    }

    @Override
    public PieceType getType() {
        return PieceType.ROOK;
    }

    @Override
    public String getSymbol() {
        return getColor() == PieceColor.WHITE ? "♖" : "♜";
    }

    @Override
    public Piece copy() {
        Rook p = new Rook(getColor());
        p.setMoved(hasMoved());
        return p;
    }

    @Override
    public List<Move> generateMoves(
            Board board, int row, int col) {
        return slidingMoves(board, row, col, DIRECTIONS);
    }
}
