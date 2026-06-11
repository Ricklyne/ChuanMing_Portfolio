import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.List;
import java.util.ArrayList;

//Tang Jin Wei, to Build a Yellow Plus
public class YPlus extends Pieces {
    private Position position;
    private String teamColor = "Yellow";
    private String pieceName = "Plus";

    public YPlus(){}

    public ImageIcon getChessIcon() {
        String imagePath = "image\\YPlus.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Plus image can't found");
            return null;
        }
    }

    public ImageIcon getFlipIcon() {
        String imagePath = "image\\YPlus.png";
        try {
            // Resize image
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Yellow Plus image can't found");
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

    public Position getPosition(){
        return position;
    }

    public List<Position> getMoveList(Pieces[][] boardWithPieces) {
        List<Position> moveList = new ArrayList<>();
        
        int boardRows = 6;
        int boardCols = 7;

        int rowPosition = position.getRow();
        int colPosition = position.getColumn();

        for(int i = rowPosition - 1; i>=0; i--){
            Position upMove  = new Position(i, colPosition);
            if(isValidMove(upMove, boardWithPieces) == false && boardWithPieces[upMove.getRow()][upMove.getColumn()] != null){
                break;
            }
            else if(isValidMove(upMove, boardWithPieces) && boardWithPieces[upMove.getRow()][upMove.getColumn()] != null){
                moveList.add(upMove);
                break;
            }
            else if(isValidMove(upMove, boardWithPieces)){
                moveList.add(upMove);
            }
        }
        
        for(int i = rowPosition + 1; i<boardRows; i++){
            Position downMove  = new Position(i, colPosition);
            if(isValidMove(downMove, boardWithPieces) == false && boardWithPieces[downMove.getRow()][downMove.getColumn()] != null){
                break;
            }
            else if(isValidMove(downMove, boardWithPieces) && boardWithPieces[downMove.getRow()][downMove.getColumn()] != null){
                moveList.add(downMove);
                break;
            }
            else if(isValidMove(downMove, boardWithPieces)){
                moveList.add(downMove);
            }
        }

        for(int i = colPosition - 1; i>=0; i--){
            Position leftMove  = new Position(rowPosition, i);
            //teammate check
            if(isValidMove(leftMove, boardWithPieces) == false && boardWithPieces[leftMove.getRow()][leftMove.getColumn()] != null){
                break;
            }
            //enemy check
            else if(isValidMove(leftMove, boardWithPieces) && boardWithPieces[leftMove.getRow()][leftMove.getColumn()] != null){
                moveList.add(leftMove);
                break;
            }
            else if(isValidMove(leftMove, boardWithPieces)){
                moveList.add(leftMove);
            }
        }

        for(int i = colPosition + 1; i<boardCols; i++){
            Position rightMove  = new Position(rowPosition, i);
            if(isValidMove(rightMove, boardWithPieces) == false && boardWithPieces[rightMove.getRow()][rightMove.getColumn()] != null){
                break;
            }
            else if(isValidMove(rightMove, boardWithPieces) && boardWithPieces[rightMove.getRow()][rightMove.getColumn()] != null){
                moveList.add(rightMove);
                break;
            }
            else if(isValidMove(rightMove, boardWithPieces)){
                moveList.add(rightMove);
            }
        }

        return moveList;
    }

    public List<Position> checkedPieceMoveList(Pieces[][] boardWithPieces) {
        List<Position> moveList = getMoveList(boardWithPieces);
        return moveList;
    }

    public boolean isValidMove(Position toPosition, Pieces[][] boardWithPieces){   
        if(boardWithPieces[toPosition.getRow()][toPosition.getColumn()] != null && boardWithPieces[toPosition.getRow()][toPosition.getColumn()].getColor() == teamColor){
            return false;
        }
        return true;
    }
}
