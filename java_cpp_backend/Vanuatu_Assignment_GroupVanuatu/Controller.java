import java.awt.event.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;

//Act as an coordinator for model and view, separate model and view
public class Controller {
    private View view;
    private Model model;
    private Position clickPosition;
    private Position selectedPiecePosition;
    private Position checkSunPosition;
    private List<Position> selectedPieceMoveList;
    private List<List<Position>> enemyPiecesMoveLists;

    //Tang Jin Wei
    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
        view.setVisible(true);

        model.initialChessBoard();

        addButtonListener();

        view.updateColorTurnLabel(model.getPlayerTurn());
        view.updateTurnCounterLabel(model.getTurnCounter());
        view.updateChessBoardView(model.getBoard());

        backToMainMenu();
        saveGame();
        loadGame();
    }

    //Soh Wei Jun
    public void backToMainMenu(){
        view.getMenuBtn().addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                view.playClickSound();
                System.out.println("Menu Button Clicked");
                int confirmation2 = JOptionPane.showConfirmDialog(null, "Are you sure you want to back to main menu?",
                        "Back to main menu", JOptionPane.YES_NO_OPTION);
                if (confirmation2 == JOptionPane.YES_OPTION) {

                    JOptionPane.showMessageDialog(null, "Back to Main Menu. . .");
                    view.dispose();
                    new TalabiaChessMainMenu();
                }
                else{
                    JOptionPane.showMessageDialog(null, "Continue to Play!");
                }

            }

        });
    }

    //Soh Wei Jun, Lee Heng Yep
    public void saveGame(){
        view.getSaveBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.playClickSound();
                try {
                    BufferedWriter bw = new BufferedWriter(new FileWriter("SaveFile.txt"));
                    for (int row = 0; row < view.chessRow; row++) {
                        for (int col = 0; col < view.chessColumn; col++) {
                            Pieces pieces = model.getBoard()[row][col];
                            String chessSave;

                            if (pieces != null) {
                                chessSave = pieces.getColor() + "," + pieces.getName() + ","
                                        + pieces.getPosition().getRow() + "," + pieces.getPosition().getColumn();
                            } else {
                                chessSave = "null";
                            }
                            bw.write(chessSave + " ");
                        }
                        bw.newLine();
                    }
                    bw.write(Integer.toString(model.getTurnCounter()));
                    bw.newLine();
                    bw.write(Boolean.toString(model.getPlayerTurn()));
                    bw.close();
                    JOptionPane.showMessageDialog(null, "Game saved successfully.");
                }

                catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Fail to save game.");
                }
                System.out.println("Save Button Clicked");
            }

        });
    }

    //Lee Heng Yep, Wong Wei Han
    public void loadGame(){
        view.getLoadBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.playClickSound();
                loadFromTextFile();
                System.out.println("Load Button Clicked");
            }
        });
    }

    //Lee Heng Yep
    public void loadFromTextFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("SaveFile.txt"))) {
            model.clearBoard();
            for (int i = 0; i < 6; i++) {
                String[] piecesInfo = br.readLine().split(" ");
                for (int j = 0; j < 7; j++) {
                    String pieceInfo = piecesInfo[j];
                    if (!pieceInfo.equals("null")) {
                        String[] pieceData = pieceInfo.split(",");
                        String color = pieceData[0];
                        String name = pieceData[1];
                        int row = Integer.parseInt(pieceData[2]);
                        int col = Integer.parseInt(pieceData[3]);
    
                        model.loadChessBoard(color, name, row, col);
                    }
                }
            }

            int turnCounter = Integer.parseInt(br.readLine());
            model.setTurnCounter(turnCounter);

            boolean isYellowTurn = Boolean.parseBoolean(br.readLine());
            model.setColorTurn(isYellowTurn);

            if (isYellowTurn == false) {
                view.updateFlipChessBoardView(model.getBoard());
            } else {
                view.updateChessBoardView(model.getBoard());
            }
            view.updateTurnCounterLabel(turnCounter);
            view.updateColorTurnLabel(isYellowTurn);

            JOptionPane.showMessageDialog(null, "Game loaded successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Fail to load game.");
        }
    }

    //Tang Jin Wei
    private class ButtonListener implements ActionListener {
        private int row;
        private int column;

        public ButtonListener(int row, int column) {
            this.row = row;
            this.column = column;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            clickPosition = new Position(row, column);
            view.playClickSound();
            selectAndMovePiece();
        }
    }

    //Tang Jin Wei
    public void addButtonListener() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                view.getChessBoardButton(i, j).addActionListener(new ButtonListener(i, j));
            }
        }
    }

    //Tang Jin Wei
    public void selectAndMovePiece() {
        if (model.getOwnColorSelectedPiece(clickPosition) != null) {
            selectedPiecePosition = clickPosition;

            view.resetColor();

            view.showSelectedPiece(selectedPiecePosition);

            selectedPieceMoveList = model.getSelectedPieceMoveList(selectedPiecePosition);

            view.showMove(selectedPieceMoveList);
        } else if (model.getOwnColorSelectedPiece(clickPosition) == null) {
            if (selectedPieceMoveList != null) {
                for (Position eachMovePosition : selectedPieceMoveList) {
                    if (clickPosition.getRow() == eachMovePosition.getRow()
                            && clickPosition.getColumn() == eachMovePosition.getColumn()) {
                        view.updateChessBoardView(model.moveSelectedPiece(selectedPiecePosition, clickPosition));
                        if (model.getIsSunCapture() == true) {
                            endGame();
                        }
                        updateTurn();

                        selectedPieceMoveList = null;
                        enemyPiecesMoveLists = model.getEnemyPiecesMoveLists();
                        checkSunPosition = model.checkSun(enemyPiecesMoveLists);

                        break;
                    }
                }
                selectedPieceMoveList = null;
            }

            view.resetColor();
            if (checkSunPosition != null) {
                view.sunCaptureHighlight(checkSunPosition);
                view.playSunCheckSound();
            }
        }
    }

    //Tang Jin Wei
    public void updateTurn() {
        model.switchTurn();
        view.updateColorTurnLabel(model.getPlayerTurn());
        view.updateTurnCounterLabel(model.getTurnCounter());

        System.err.println(model.getTurnCounter());
        if (model.getTurnCounter() % 2 == 0) {
            if (model.getTurnCounter() % 4 == 0) {
                model.plusTimeTransForm();
            }
            view.updateChessBoardView(model.flipBoard());
        } else {
            view.updateFlipChessBoardView(model.flipBoard());
        }
    }

    //Tang Jin Wei
    public void endGame() {
        view.playWinSound();
        if (model.getPlayerTurn() == true) {
            JOptionPane.showMessageDialog(null, "YELLOW WIN!");
        } else {
            JOptionPane.showMessageDialog(null, "BLUE WIN!");
        }

        view.dispose();
        new TalabiaChessMainMenu();
    }
}