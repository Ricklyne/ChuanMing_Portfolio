import java.util.List;
import javax.swing.ImageIcon;

//Tang Jin Wei, an abstract class for Pieces to inherit
public abstract class Pieces {
    public abstract ImageIcon getChessIcon();
    public abstract ImageIcon getFlipIcon();
    public abstract String getColor();
    public abstract String getName();
    public abstract void setPosition(Position position);
    public abstract Position getPosition();
    public abstract List<Position> getMoveList(Pieces[][] boardWithPieces);
    public abstract List<Position> checkedPieceMoveList(Pieces[][] boardWithPieces);
    public abstract boolean isValidMove(Position toPosition, Pieces[][] boardWithPieces);
}
