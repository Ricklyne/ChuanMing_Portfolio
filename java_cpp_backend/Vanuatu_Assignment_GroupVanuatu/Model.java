import java.util.List;
import java.util.ArrayList;

//Represent a place for data storing and changing, pieces, Move Pieces
public class Model {
    private Pieces[][] board = new Pieces[6][7];
    private int boardRows = 6;
    private int boardCols = 7;

    private Pieces[][] bluePieces;
    private Pieces[][] yellowPieces;

    private int turnCounter = 0;
    private boolean isYellowTurn;
    private String yellowTurn = "Yellow", blueTurn = "Blue";
    private boolean isSunCapture = false;

    //Tang Jin Wei
    public Model() {
        bluePieces = new Pieces[][] {
                { new BPlus(), new BHourglass(), new BTime(), new BSun(), new BTime(), new BHourglass(), new BPlus() },
                { new BPoint(), new BPoint(), new BPoint(), new BPoint(), new BPoint(), new BPoint(), new BPoint() },
        };

        // arrange yellowPieces
        yellowPieces = new Pieces[][] {
                { new YPlus(), new YHourglass(), new YTime(), new YSun(), new YTime(), new YHourglass(), new YPlus() },
                { new YPoint(), new YPoint(), new YPoint(), new YPoint(), new YPoint(), new YPoint(), new YPoint() },
        };

        isYellowTurn = true;
    }

    //Tang Jin Wei
    public void initialChessBoard() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                Position setPosition = new Position(i, j);
                if (i == 0) {
                    board[i][j] = bluePieces[0][j];
                    board[i][j].setPosition(setPosition);
                } else if (i == 1) {
                    board[i][j] = bluePieces[1][j];
                    board[i][j].setPosition(setPosition);
                } else if (i == 4) {
                    board[i][j] = yellowPieces[1][j];
                    board[i][j].setPosition(setPosition);
                } else if (i == 5) {
                    board[i][j] = yellowPieces[0][j];
                    board[i][j].setPosition(setPosition);
                }
            }
        }
    }

    //Lee Heng Yep
    public void loadChessBoard(String color, String name, int row, int col) {
        Position setPosition = new Position(row, col);
        if (color.equals("Blue")) {
            board[row][col] = createBluePiece(name);
        } else if (color.equals("Yellow")) {
            board[row][col] = createYellowPiece(name);
        } else {
            board[row][col] = null;
        }
        if (board[row][col] != null) {
            board[row][col].setPosition(setPosition);
        }
    }

    //Lee Heng Yep
    public void clearBoard() {
        for (int i = 0; i < boardRows; i++) {
            for (int j = 0; j < boardCols; j++) {
                board[i][j] = null;
            }
        }
    }

    //Lee Heng Yep
    private Pieces createBluePiece(String name) {
        switch (name) {
            case "Plus":
                return new BPlus();
            case "Hourglass":
                return new BHourglass();
            case "Time":
                return new BTime();
            case "Sun":
                return new BSun();
            case "Point":
                return new BPoint();
            default:
                return null;
        }
    }

    //Lee Heng Yep
    private Pieces createYellowPiece(String name) {
        switch (name) {
            case "Plus":
                return new YPlus();
            case "Hourglass":
                return new YHourglass();
            case "Time":
                return new YTime();
            case "Sun":
                return new YSun();
            case "Point":
                return new YPoint();
            default:
                return null;
        }
    }

    //Tang Jin Wei
    public int getTurnCounter() {
        return turnCounter;
    }

    //Tang Jin Wei
    public void switchTurn() {
        isYellowTurn = !isYellowTurn;
    }

    //Tang Jin Wei
    public boolean getPlayerTurn() {
        return isYellowTurn;
    }

    //Tang Jin Wei
    public String turnColorPlayer() {
        if (isYellowTurn == true) {
            return yellowTurn;
        } else {
            return blueTurn;
        }
    }

    //Tang Jin Wei
    public boolean getIsSunCapture() {
        return isSunCapture;
    }

    //Tang Jin Wei
    public Pieces[][] getBoard() {
        return board;
    }

    //Tang Jin Wei
    public Pieces getOwnColorSelectedPiece(Position selectedPosition) {
        if (board[selectedPosition.getRow()][selectedPosition.getColumn()] != null) {
            if (board[selectedPosition.getRow()][selectedPosition.getColumn()].getColor() == turnColorPlayer()) {
                return board[selectedPosition.getRow()][selectedPosition.getColumn()];
            }

            if (board[selectedPosition.getRow()][selectedPosition.getColumn()].getColor() == turnColorPlayer()) {
                return board[selectedPosition.getRow()][selectedPosition.getColumn()];
            }
            return null;
        } else {
            return null;
        }
    }

    //Tang Jin Wei
    public List<Position> getSelectedPieceMoveList(Position selectedPiecePosition) {
        if (board[selectedPiecePosition.getRow()][selectedPiecePosition.getColumn()] != null) {
            List<Position> selectedPieceMoveList = board[selectedPiecePosition.getRow()][selectedPiecePosition
                    .getColumn()].getMoveList(board);
            return selectedPieceMoveList;
        } else {
            return null;
        }
    }

    //Tang Jin Wei
    public Pieces[][] moveSelectedPiece(Position fromPosition, Position toPosition) {

        if (board[toPosition.getRow()][toPosition.getColumn()] != null
                && board[toPosition.getRow()][toPosition.getColumn()].getName() == "Sun") {
            isSunCapture = true;
        }
        board[toPosition.getRow()][toPosition.getColumn()] = null;
        board[toPosition.getRow()][toPosition.getColumn()] = board[fromPosition.getRow()][fromPosition.getColumn()];
        board[fromPosition.getRow()][fromPosition.getColumn()] = null;

        turnCounter++;
        return board;
    }

    //Tang Jin Wei
    public Pieces[][] flipBoard() {
        Pieces[][] tempBoard = new Pieces[boardRows][boardCols];

        for (int i = 0; i < boardRows; i++) {
            for (int j = 0; j < boardCols; j++) {
                Position setPosition = new Position(i, j);
                tempBoard[i][j] = board[boardRows - 1 - i][boardCols - 1 - j];
                if (tempBoard[i][j] != null) {
                    tempBoard[i][j].setPosition(setPosition);
                }
            }
        }

        board = tempBoard;
        return board;
    }

    //Tang Jin Wei
    public List<List<Position>> getEnemyPiecesMoveLists() {
        List<List<Position>> enemyPiecesMoveLists = new ArrayList<>();
        for (int i = 0; i < boardRows; i++) {
            for (int j = 0; j < boardCols; j++) {
                if (board[i][j] != null && board[i][j].getColor() != turnColorPlayer()) {
                    List<Position> pieceNextMove = board[i][j].checkedPieceMoveList(board);
                    enemyPiecesMoveLists.add(pieceNextMove);
                } else {
                    continue;
                }
            }
        }

        return enemyPiecesMoveLists;
    }

    //Tang Jin Wei
    public Position checkSun(List<List<Position>> enemyPiecesMoveLists) {
        for (List<Position> singleEnemyPieceMoveList : enemyPiecesMoveLists) {
            for (Position position : singleEnemyPieceMoveList) {
                if (board[position.getRow()][position.getColumn()] != null
                        && board[position.getRow()][position.getColumn()].getColor() == turnColorPlayer()
                        && board[position.getRow()][position.getColumn()].getName() == "Sun") {
                    return position;
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    //Tang Jin Wei
    public void plusTimeTransForm() {
        for (int i = 0; i < boardRows; i++) {
            for (int j = 0; j < boardCols; j++) {
                if (board[i][j] == null) {
                    continue;
                } else if (board[i][j] != null && board[i][j].getColor() == "Yellow"
                        && board[i][j].getName() == "Plus") {
                    board[i][j] = new YTime();
                } else if (board[i][j] != null && board[i][j].getColor() == "Yellow"
                        && board[i][j].getName() == "Time") {
                    board[i][j] = new YPlus();
                } else if (board[i][j] != null && board[i][j].getColor() == "Blue"
                        && board[i][j].getName() == "Plus") {
                    board[i][j] = new BTime();
                } else if (board[i][j] != null && board[i][j].getColor() == "Blue"
                        && board[i][j].getName() == "Time") {
                    board[i][j] = new BPlus();
                }
            }
        }
    }

    //Tang Jin Wei
    public void setTurnCounter(int turnCounter) {
        this.turnCounter = turnCounter;
    }

    //Tang Jin Wei
    public void setColorTurn(boolean isYellowTurn) {
        this.isYellowTurn = isYellowTurn;
    }

    //Tang Jin Wei
    public void setBoardWithPieces(Pieces[][] board) {
        this.board = board;
    }

}
