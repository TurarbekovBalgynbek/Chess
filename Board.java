package chess;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Board implements Serializable, MoveValidator {

    private static final long serialVersionUID = 1L;

    private Piece[][] cells;
    private PieceColor currentTurn;
    private int enPassantRow;
    private int enPassantCol;
    private GameStatus status;

    public Board() {
        initialize(true);
    }

    private Board(boolean setup) {
        initialize(setup);
    }

    private void initialize(boolean setup) {
        cells = new Piece[8][8];
        currentTurn = PieceColor.WHITE;
        enPassantRow = -1;
        enPassantCol = -1;
        status = GameStatus.ACTIVE;

        if (setup) {
            setupPieces();
            updateStatus();
        }
    }

    private void setupPieces() {
        for (int c = 0; c < 8; c++) {
            cells[1][c] = new Pawn(PieceColor.BLACK);
            cells[6][c] = new Pawn(PieceColor.WHITE);
        }

        Piece[] black = {
            new Rook(PieceColor.BLACK),
            new Knight(PieceColor.BLACK),
            new Bishop(PieceColor.BLACK),
            new Queen(PieceColor.BLACK),
            new King(PieceColor.BLACK),
            new Bishop(PieceColor.BLACK),
            new Knight(PieceColor.BLACK),
            new Rook(PieceColor.BLACK)
        };

        Piece[] white = {
            new Rook(PieceColor.WHITE),
            new Knight(PieceColor.WHITE),
            new Bishop(PieceColor.WHITE),
            new Queen(PieceColor.WHITE),
            new King(PieceColor.WHITE),
            new Bishop(PieceColor.WHITE),
            new Knight(PieceColor.WHITE),
            new Rook(PieceColor.WHITE)
        };

        for (int c = 0; c < 8; c++) {
            cells[0][c] = black[c];
            cells[7][c] = white[c];
        }
    }

    public static boolean inside(int row, int col) {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    public Piece getPiece(int row, int col) {
        if (!inside(row, col)) {
            return null;
        }
        return cells[row][col];
    }

    public PieceColor getCurrentTurn() {
        return currentTurn;
    }

    public GameStatus getStatus() {
        return status;
    }

    public int getEnPassantRow() {
        return enPassantRow;
    }

    public int getEnPassantCol() {
        return enPassantCol;
    }

    public boolean isGameOver() {
        return status == GameStatus.CHECKMATE
                || status == GameStatus.STALEMATE;
    }

    @Override
    public boolean isLegalMove(Move move) {
        if (move == null
                || !inside(move.getFromRow(), move.getFromCol())
                || !inside(move.getToRow(), move.getToCol())) {
            return false;
        }

        return getLegalMoves(
                move.getFromRow(), move.getFromCol())
                .stream()
                .anyMatch(m ->
                        m.getToRow() == move.getToRow()
                        && m.getToCol() == move.getToCol());
    }

    @Override
    public List<Move> getLegalMoves(int row, int col) {
        if (!inside(row, col)) {
            return new ArrayList<>();
        }

        Piece piece = cells[row][col];

        if (piece == null || piece.getColor() != currentTurn) {
            return new ArrayList<>();
        }

        return getLegalMovesForColor(row, col, currentTurn);
    }

    private List<Move> getLegalMovesForColor(
            int row, int col, PieceColor color) {

        Piece piece = cells[row][col];

        if (piece == null || piece.getColor() != color) {
            return new ArrayList<>();
        }

        List<Move> candidates =
                new ArrayList<>(piece.generateMoves(this, row, col));

        if (piece.getType() == PieceType.KING) {
            addCastlingMoves(candidates, row, col, color);
        }

        return candidates.stream()
                .filter(move -> {
                    Board copy = copy();
                    copy.applyUnchecked(move);
                    return !copy.isInCheck(color);
                })
                .collect(Collectors.toList());
    }

    private void addCastlingMoves(
            List<Move> moves, int row, int col, PieceColor color) {

        Piece king = cells[row][col];

        if (king.hasMoved() || isInCheck(color)) {
            return;
        }

        int homeRow = color == PieceColor.WHITE ? 7 : 0;

        if (row != homeRow || col != 4) {
            return;
        }

        Piece kingRook = cells[homeRow][7];

        if (kingRook instanceof Rook
                && kingRook.getColor() == color
                && !kingRook.hasMoved()
                && cells[homeRow][5] == null
                && cells[homeRow][6] == null
                && !isSquareAttacked(
                        homeRow, 5, color.opposite())
                && !isSquareAttacked(
                        homeRow, 6, color.opposite())) {

            moves.add(new Move(row, col, homeRow, 6));
        }

        Piece queenRook = cells[homeRow][0];

        if (queenRook instanceof Rook
                && queenRook.getColor() == color
                && !queenRook.hasMoved()
                && cells[homeRow][1] == null
                && cells[homeRow][2] == null
                && cells[homeRow][3] == null
                && !isSquareAttacked(
                        homeRow, 3, color.opposite())
                && !isSquareAttacked(
                        homeRow, 2, color.opposite())) {

            moves.add(new Move(row, col, homeRow, 2));
        }
    }

    public boolean isInCheck(PieceColor color) {
        int kingRow = -1;
        int kingCol = -1;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = cells[r][c];

                if (p != null
                        && p.getType() == PieceType.KING
                        && p.getColor() == color) {
                    kingRow = r;
                    kingCol = c;
                    break;
                }
            }
        }

        if (kingRow == -1) {
            return true;
        }

        return isSquareAttacked(
                kingRow, kingCol, color.opposite());
    }

    public boolean isSquareAttacked(
            int row, int col, PieceColor attacker) {

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = cells[r][c];

                if (p == null || p.getColor() != attacker) {
                    continue;
                }

                int dr = row - r;
                int dc = col - c;

                switch (p.getType()) {
                    case PAWN:
                        int direction =
                                attacker == PieceColor.WHITE ? -1 : 1;

                        if (dr == direction && Math.abs(dc) == 1) {
                            return true;
                        }
                        break;

                    case KNIGHT:
                        if (Math.abs(dr) * Math.abs(dc) == 2) {
                            return true;
                        }
                        break;

                    case KING:
                        if (Math.max(
                                Math.abs(dr), Math.abs(dc)) == 1) {
                            return true;
                        }
                        break;

                    case ROOK:
                        if ((dr == 0 || dc == 0)
                                && clearPath(r, c, row, col)) {
                            return true;
                        }
                        break;

                    case BISHOP:
                        if (Math.abs(dr) == Math.abs(dc)
                                && dr != 0
                                && clearPath(r, c, row, col)) {
                            return true;
                        }
                        break;

                    case QUEEN:
                        if ((dr == 0 || dc == 0
                                || Math.abs(dr) == Math.abs(dc))
                                && (dr != 0 || dc != 0)
                                && clearPath(r, c, row, col)) {
                            return true;
                        }
                        break;
                }
            }
        }

        return false;
    }

    private boolean clearPath(
            int fromRow, int fromCol, int toRow, int toCol) {

        int dr = Integer.compare(toRow, fromRow);
        int dc = Integer.compare(toCol, fromCol);

        int r = fromRow + dr;
        int c = fromCol + dc;

        while (r != toRow || c != toCol) {
            if (cells[r][c] != null) {
                return false;
            }

            r += dr;
            c += dc;
        }

        return true;
    }

    public void makeMove(Move move) throws InvalidMoveException {
        if (isGameOver()) {
            throw new InvalidMoveException("The game has ended.");
        }

        if (!isLegalMove(move)) {
            throw new InvalidMoveException("Illegal move.");
        }

        applyUnchecked(move);
        updateStatus();
    }

    private void applyUnchecked(Move move) {
        Piece piece = cells[move.getFromRow()][move.getFromCol()];
        Piece captured = cells[move.getToRow()][move.getToCol()];

        boolean pawnMove = piece.getType() == PieceType.PAWN;

        boolean enPassant =
                pawnMove
                && move.getToRow() == enPassantRow
                && move.getToCol() == enPassantCol
                && captured == null
                && move.getFromCol() != move.getToCol();

        boolean castling =
                piece.getType() == PieceType.KING
                && Math.abs(
                        move.getToCol() - move.getFromCol()) == 2;

        if (enPassant) {
            cells[move.getFromRow()][move.getToCol()] = null;
        }

        cells[move.getToRow()][move.getToCol()] = piece;
        cells[move.getFromRow()][move.getFromCol()] = null;

        piece.setMoved(true);

        if (castling) {
            if (move.getToCol() == 6) {
                Piece rook = cells[move.getToRow()][7];
                cells[move.getToRow()][5] = rook;
                cells[move.getToRow()][7] = null;
                rook.setMoved(true);
            } else {
                Piece rook = cells[move.getToRow()][0];
                cells[move.getToRow()][3] = rook;
                cells[move.getToRow()][0] = null;
                rook.setMoved(true);
            }
        }

        if (pawnMove
                && (move.getToRow() == 0 || move.getToRow() == 7)) {

            PieceType promotion = move.getPromotion();

            if (promotion == null
                    || promotion == PieceType.PAWN
                    || promotion == PieceType.KING) {
                promotion = PieceType.QUEEN;
            }

            Piece promoted;

            switch (promotion) {
                case ROOK:
                    promoted = new Rook(piece.getColor());
                    break;
                case BISHOP:
                    promoted = new Bishop(piece.getColor());
                    break;
                case KNIGHT:
                    promoted = new Knight(piece.getColor());
                    break;
                default:
                    promoted = new Queen(piece.getColor());
                    break;
            }

            promoted.setMoved(true);
            cells[move.getToRow()][move.getToCol()] = promoted;
        }

        enPassantRow = -1;
        enPassantCol = -1;

        if (pawnMove
                && Math.abs(
                        move.getToRow() - move.getFromRow()) == 2) {
            enPassantRow =
                    (move.getFromRow() + move.getToRow()) / 2;
            enPassantCol = move.getFromCol();
        }

        currentTurn = currentTurn.opposite();
    }

    private void updateStatus() {
        boolean check = isInCheck(currentTurn);
        boolean hasMoves = false;

        for (int r = 0; r < 8 && !hasMoves; r++) {
            for (int c = 0; c < 8 && !hasMoves; c++) {
                Piece p = cells[r][c];

                if (p != null && p.getColor() == currentTurn) {
                    hasMoves = !getLegalMovesForColor(
                            r, c, currentTurn).isEmpty();
                }
            }
        }

        if (!hasMoves) {
            status = check
                    ? GameStatus.CHECKMATE
                    : GameStatus.STALEMATE;
        } else {
            status = check
                    ? GameStatus.CHECK
                    : GameStatus.ACTIVE;
        }
    }

    public Board copy() {
        Board b = new Board(false);

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                b.cells[r][c] = cells[r][c] == null
                        ? null : cells[r][c].copy();
            }
        }

        b.currentTurn = currentTurn;
        b.enPassantRow = enPassantRow;
        b.enPassantCol = enPassantCol;
        b.status = status;

        return b;
    }

    public int getPieceCount(PieceColor color) {
        int count = 0;

        for (Piece[] row : cells) {
            for (Piece piece : row) {
                if (piece != null && piece.getColor() == color) {
                    count++;
                }
            }
        }

        return count;
    }

    public String getStatusText() {
        switch (status) {
            case CHECK:
                return currentTurn + " is in check!";
            case CHECKMATE:
                return "Checkmate! " + currentTurn.opposite()
                        + " wins.";
            case STALEMATE:
                return "Draw by stalemate.";
            default:
                return currentTurn + " to move.";
        }
    }
}
