import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

//Tang Jin Wei, to Build a Yellow Hourglass
public class YHourglass extends Pieces{

    private Position position;
    private String teamColor = "Yellow";
    private String pieceName = "Hourglass";

    public YHourglass(){};

    public ImageIcon getChessIcon() {
        String imagePath = "image\\YHourglass.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Hourglass image can't found");
            return null;
        }
    }
    
    public ImageIcon getFlipIcon() {
        String imagePath = "image\\YHourglass.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Hourglass image can't found");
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

        Position upLeft = new Position(position.getRow() - 2, position.getColumn() - 1);
        Position upRight = new Position(position.getRow() - 2, position.getColumn() + 1);

        Position leftUp = new Position(position.getRow() - 1, position.getColumn() - 2);
        Position leftDown = new Position(position.getRow() + 1, position.getColumn() - 2);

        Position downLeft = new Position(position.getRow() + 2, position.getColumn() - 1);
        Position downRight = new Position(position.getRow() + 2, position.getColumn() + 1);

        Position rightUp = new Position(position.getRow() - 1, position.getColumn() + 2);
        Position rightLeft = new Position(position.getRow() + 1, position.getColumn() + 2);
        
        if(isValidMove(upLeft, boardWithPieces)){
            moveList.add(upLeft);
        }
        if(isValidMove(upRight, boardWithPieces)){
            moveList.add(upRight);
        }
        if(isValidMove(leftUp, boardWithPieces)){
            moveList.add(leftUp);
        }
        if(isValidMove(leftDown, boardWithPieces)){
            moveList.add(leftDown);
        }
        if(isValidMove(downLeft, boardWithPieces)){
            moveList.add(downLeft);
        }
        if(isValidMove(downRight, boardWithPieces)){
            moveList.add(downRight);
        }
        if(isValidMove(rightUp, boardWithPieces)){
            moveList.add(rightUp);
        }
        if(isValidMove(rightLeft, boardWithPieces)){
            moveList.add(rightLeft);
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

