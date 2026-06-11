import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

//Tang Jin Wei, to Build a Blue Point
public class BPoint extends Pieces{
    private Position position;
    private String teamColor = "Blue";
    private String pieceName = "Point";
    private boolean reachTop = false;
    private boolean reachFlipTop = false;

    public BPoint(){};

    public ImageIcon getChessIcon() {
        String imagePath = "image\\BPoint.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Blue Point image can't found");
            return null;
        }
    }
    
    public ImageIcon getFlipIcon() {
        String imagePath = "image\\BPointRotate.png";
        try {
            Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
            Image resizedImage = image.getScaledInstance(80, 80, Image.SCALE_SMOOTH);

            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Blue Point image can't found");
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

        int bottomRow = 5;
        int topRow = 0;

        Position oneStep = new Position(position.getRow() - 1, position.getColumn());
        Position twoStep = new Position(position.getRow() - 2, position.getColumn());
        Position backOneStep = new Position(position.getRow() + 1, position.getColumn());
        Position backTwoStep = new Position(position.getRow() + 2, position.getColumn());
        
        if(position.getRow() == topRow){
            reachTop = true;
        }
        else if(position.getRow() == bottomRow){
            reachTop = false;
        }
        
        if (reachTop == false) {
            if(isValidMove(oneStep, boardWithPieces)){
                moveList.add(oneStep);
            }
            if(boardWithPieces[oneStep.getRow()][oneStep.getColumn()] == null){
                if(isValidMove(twoStep, boardWithPieces)){
                    moveList.add(twoStep);
                }
            }
        }
        else if(reachTop == true){
            if(isValidMove(backOneStep, boardWithPieces)){
                moveList.add(backOneStep);
            }
            if(boardWithPieces[backOneStep.getRow()][backOneStep.getColumn()] == null){
                if(isValidMove(backTwoStep, boardWithPieces)){
                    moveList.add(backTwoStep);
                }
            }
        }
        return moveList;
    }

    public List<Position> checkedPieceMoveList(Pieces[][] boardWithPieces) {
        List<Position> moveList = new ArrayList<>();
        
        Position oneStep = new Position(position.getRow() - 1, position.getColumn());
        Position twoStep = new Position(position.getRow() - 2, position.getColumn());
        Position backOneStep = new Position(position.getRow() + 1, position.getColumn());
        Position backTwoStep = new Position(position.getRow() + 2, position.getColumn());

        int bottomRow = 0;
        int topRow = 5;

        if(position.getRow() == topRow){
            reachFlipTop = true;
        }
        else if(position.getRow() == bottomRow){
            reachFlipTop = false;
        }

        if (reachFlipTop == true) {
            if(isValidMove(oneStep, boardWithPieces)){
                moveList.add(oneStep);
            }
            if(boardWithPieces[oneStep.getRow()][oneStep.getColumn()] == null){
                if(isValidMove(twoStep, boardWithPieces)){
                    moveList.add(twoStep);
                }
            }
            
        }
        else if(reachFlipTop == false){
            if(isValidMove(backOneStep, boardWithPieces)){
                moveList.add(backOneStep);
            }
            if(boardWithPieces[backOneStep.getRow()][backOneStep.getColumn()] == null){
                if(isValidMove(backTwoStep, boardWithPieces)){
                    moveList.add(backTwoStep);
                }
            }
        }

        return moveList;
    }

    //check valid move
    public boolean isValidMove(Position toPosition, Pieces[][] boardWithPieces) {
        if(toPosition.getRow() < 0  || toPosition.getRow() > 5){
            return false;
        }        
        if(boardWithPieces[toPosition.getRow()][toPosition.getColumn()] != null && boardWithPieces[toPosition.getRow()][toPosition.getColumn()].getColor() == teamColor){
            return false;
        }
        return true;
    }
}
