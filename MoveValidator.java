
package chess;

import java.util.List;

public interface MoveValidator {

    boolean isLegalMove(Move move);

    List<Move> getLegalMoves(int row, int col);
}
