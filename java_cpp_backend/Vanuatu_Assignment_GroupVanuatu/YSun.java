import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

//Loo Chuan Ming, Tang Jin Wei, to Build a Yellow Sun
public class YSun extends Pieces{

    private Position position;
    private String teamColor = "Yellow";
    private String pieceName = "Sun";

    public YSun(){};

    public ImageIcon getChessIcon() {
        String imagePath = "image\\YSun.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Sun image can't found");
            return null;
        }
    }
    
    public ImageIcon getFlipIcon() {
        String imagePath = "image\\YSun.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Sun image can't found");
            return null;
        }
    }

    public String getColor(){
        return teamColor;
    }

    public String getName(){
        return pieceName;
    }

    public void setPosition(Position currentPosition) {
        position = currentPosition;
    }

    public Position getPosition() {
        return position;
    }

    public List<Position> getMoveList(Pieces[][] boardWithPieces) {
        List<Position> moveList = new ArrayList<>();

        Position upLeft = new Position(position.getRow() - 1, position.getColumn() - 1);
        Position Up = new Position(position.getRow() - 1, position.getColumn());
        Position leftUp = new Position(position.getRow() - 1, position.getColumn() + 1);

        Position downLeft = new Position(position.getRow() + 1, position.getColumn() - 1);
        Position Down = new Position(position.getRow() + 1, position.getColumn());
        Position downRight = new Position(position.getRow() + 1, position.getColumn() + 1);

        Position Left = new Position(position.getRow(), position.getColumn() - 1);
        Position Right = new Position(position.getRow(), position.getColumn() + 1);
        
        if(isValidMove(upLeft, boardWithPieces)){
            moveList.add(upLeft);
        }
        if(isValidMove(Up, boardWithPieces)){
            moveList.add(Up);
        }
        if(isValidMove(leftUp, boardWithPieces)){
            moveList.add(leftUp);
        }
        if(isValidMove(downLeft, boardWithPieces)){
            moveList.add(downLeft);
        }
        if(isValidMove(Down, boardWithPieces)){
            moveList.add(Down);
        }
        if(isValidMove(downRight, boardWithPieces)){
            moveList.add(downRight);
        }
        if(isValidMove(Left, boardWithPieces)){
            moveList.add(Left);
        }
        if(isValidMove(Right, boardWithPieces)){
            moveList.add(Right);
        }
        return moveList;
    }

    public List<Position> checkedPieceMoveList(Pieces[][] boardWithPieces) {
        List<Position> moveList = getMoveList(boardWithPieces);
        return moveList;
    }

    public boolean isValidMove(Position toPosition, Pieces[][] boardWithPieces) {
        if(toPosition.getRow() < 0 || toPosition.getColumn() < 0 || toPosition.getRow() > 5 || toPosition.getColumn() > 6){
            return false;
        }
        if(boardWithPieces[toPosition.getRow()][toPosition.getColumn()] != null && boardWithPieces[toPosition.getRow()][toPosition.getColumn()].getColor() == teamColor){
            return false;
        }
        return true;
    }
}

