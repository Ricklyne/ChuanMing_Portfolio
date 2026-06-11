import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

//Tang Jin Wei, to Build a Yellow Time
public class YTime extends Pieces{

    private Position position;
    private String teamColor = "Yellow";
    private String pieceName = "Time";

    public YTime(){};

    public ImageIcon getChessIcon() {
        String imagePath = "image\\YTime.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Time image can't found");
            return null;
        }
    }
    
    //get the FlipIcon
    public ImageIcon getFlipIcon() {
        String imagePath = "image\\YTime.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Time image can't found");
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

        int boardRows = 6;
        int boardCols = 7;

        int rowPosition = position.getRow();
        int colPosition = position.getColumn();

        for(int up = rowPosition - 1, left = colPosition - 1; up>=0 && left>=0; up--, left--){
            Position upLeft = new Position(up, left);

            if(isValidMove(upLeft, boardWithPieces) && boardWithPieces[upLeft.getRow()][upLeft.getColumn()] != null){
                moveList.add(upLeft);
                break;
            }
            else if(isValidMove(upLeft, boardWithPieces) == false && boardWithPieces[upLeft.getRow()][upLeft.getColumn()] != null){
                break;
            }
            else if(isValidMove(upLeft, boardWithPieces) == true && boardWithPieces[upLeft.getRow()][upLeft.getColumn()] == null){
                moveList.add(upLeft);
            }
        }

        for(int up = rowPosition - 1, right = colPosition + 1; up >= 0 && right < boardCols; up--, right++){
            Position upRight = new Position(up, right);

            if(isValidMove(upRight, boardWithPieces) && boardWithPieces[upRight.getRow()][upRight.getColumn()] != null){
                moveList.add(upRight);
                break;
            }
            else if(isValidMove(upRight, boardWithPieces) == false && boardWithPieces[upRight.getRow()][upRight.getColumn()] != null){
                break;
            }
            else if(isValidMove(upRight, boardWithPieces) == true && boardWithPieces[upRight.getRow()][upRight.getColumn()] == null){
                moveList.add(upRight);
            }
        }

        for(int down = rowPosition + 1, left = colPosition - 1; down < boardRows && left >= 0; down++, left--){
            Position downLeft = new Position(down, left);

            if(isValidMove(downLeft, boardWithPieces) && boardWithPieces[downLeft.getRow()][downLeft.getColumn()] != null){
                moveList.add(downLeft);
                break;
            }
            else if(isValidMove(downLeft, boardWithPieces) == false && boardWithPieces[downLeft.getRow()][downLeft.getColumn()] != null){
                break;
            }
            else if(isValidMove(downLeft, boardWithPieces) == true && boardWithPieces[downLeft.getRow()][downLeft.getColumn()] == null){
                moveList.add(downLeft);
            }
        }

        for(int down = rowPosition + 1, right = colPosition + 1; down < boardRows && right < boardCols; down++, right++){
            Position downRight = new Position(down, right);

            if(isValidMove(downRight, boardWithPieces) && boardWithPieces[downRight.getRow()][downRight.getColumn()] != null){
                moveList.add(downRight);
                break;
            }
            else if(isValidMove(downRight, boardWithPieces) == false && boardWithPieces[downRight.getRow()][downRight.getColumn()] != null){
                break;
            }
            else if(isValidMove(downRight, boardWithPieces) == true && boardWithPieces[downRight.getRow()][downRight.getColumn()] == null){
                moveList.add(downRight);
            }
        }
        
        return moveList;
    }

    public List<Position> checkedPieceMoveList(Pieces[][] boardWithPieces) {
        List<Position> moveList = getMoveList(boardWithPieces);
        return moveList;
    }

    public boolean isValidMove(Position toPosition, Pieces[][] boardWithPieces) {
        if(boardWithPieces[toPosition.getRow()][toPosition.getColumn()] != null && boardWithPieces[toPosition.getRow()][toPosition.getColumn()].getColor() == teamColor){
            return false;
        }

        return true;
    }
}

