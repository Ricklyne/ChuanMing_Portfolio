import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import javax.swing.border.Border;
import java.util.List;

//Visualize the data contain in Model
public class View extends JFrame{

    private JPanel panel = new JPanel(new BorderLayout());
    private JPanel displayPanel = new JPanel(new GridLayout(1, 4));
    private JLabel turnColorLabel = new JLabel("Color's turn");
    private JLabel turnCounterLabel = new JLabel("Turn : ");
    private JButton menuButton = new JButton("Menu");
    private JButton saveButton = new JButton("Save");
    
    //Lee Heng Yep
    private JButton loadButton = new JButton("Load");
    
    int chessRow = 6, chessColumn = 7;

    private JPanel chessBoardPanel = new JPanel(new GridLayout(chessRow, chessColumn));
    private JButton[][] chessBoardButton = new JButton[chessRow][chessColumn];
    
    //Tang Jin Wei
    public View() {
        super("Talabia Chess");
        displayPanel.add(turnCounterLabel);
        displayPanel.add(turnColorLabel);
        displayPanel.add(menuButton);
        displayPanel.add(saveButton);
        //Lee Heng Yep
        displayPanel.add(loadButton);
        Border chessBoardBorder = BorderFactory.createLineBorder(new Color(56, 93, 138, 255), 2);

        for (int i = 0; i < chessRow; i++) {
            for (int j = 0; j < chessColumn; j++) {
                chessBoardButton[i][j] = new JButton();
                chessBoardButton[i][j].setBorder(chessBoardBorder);
                chessBoardButton[i][j].setBackground(Color.WHITE);
                chessBoardPanel.add(chessBoardButton[i][j]);
            }
        }

        panel.add(displayPanel, BorderLayout.NORTH);
        panel.add(chessBoardPanel, BorderLayout.CENTER);
        this.add(panel);

        setSize(650, 650);
        setMinimumSize(new Dimension(650, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

    }

    //Tang Jin Wei
    public void playClickSound() {
        String soundFilePath = "sound/click.wav";
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(soundFilePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Tang Jin Wei
    public void playSunCheckSound() {
        String soundFilePath = "sound/check.wav";
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(soundFilePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Tang Jin Wei
    public void playWinSound() {
        String soundFilePath = "sound/winner.wav";
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(soundFilePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Tang Jin Wei
    public void resetColor(){
        for (int i = 0; i < chessRow; i++) {
            for (int j = 0; j < chessColumn; j++) {
                chessBoardButton[i][j].setBackground(Color.WHITE);
            }
        }
    }

    //Tang Jin Wei
    public void updateColorTurnLabel(boolean isYellowTurn){
        if(isYellowTurn == true){
            turnColorLabel.setText("Yellow Turn");
            turnColorLabel.setForeground(new Color(204, 202, 51));
        }
        else{
            turnColorLabel.setText("Blue Turn");
            turnColorLabel.setForeground(new Color(0, 38, 153));
        }
    }

    //Tang Jin Wei
    public void updateTurnCounterLabel(int turnCounter){
        int turnCounterView = ++turnCounter;
        turnCounterLabel.setText("Turn : " + turnCounterView);
    }

    //Soh Wei Jun
    public JButton getSaveBtn(){
        return saveButton;
    }

    //Lee Heng Yep
    public JButton getLoadBtn() {
        return loadButton;
    }

    //Soh Wei Jun
    public JButton getMenuBtn()
    {
        return menuButton;
    }

    //Tang Jin Wei
    public JButton getChessBoardButton(int row, int column) {
        return chessBoardButton[row][column];
    }

    //Tang Jin Wei
    public void updateChessBoardView(Pieces[][] chessBoard) {        
        for (int i = 0; i < chessRow; i++) {
            for (int j = 0; j < chessColumn; j++) {
                Icon pieceIcon = null;
                if(chessBoard[i][j] != null){
                    pieceIcon = chessBoard[i][j].getChessIcon();
                }
                chessBoardButton[i][j].setIcon(pieceIcon);
            }
        }
    }

    //Tang Jin Wei
    public void updateFlipChessBoardView(Pieces[][] chessBoard) {
        for (int i = 0; i < chessRow; i++) {
            for (int j = 0; j < chessColumn; j++) {
                Icon pieceIcon = null;
                if(chessBoard[i][j] != null){
                    pieceIcon = chessBoard[i][j].getFlipIcon();
                }
                chessBoardButton[i][j].setIcon(pieceIcon);
            }
        }
    }

    //Tang Jin Wei
    public void showSelectedPiece(Position selectedPiecePosition){
        for (int i = 0; i < chessRow; i++) {
            for (int j = 0; j < chessColumn; j++) {
                chessBoardButton[selectedPiecePosition.getRow()][selectedPiecePosition.getColumn()].setBackground(Color.WHITE);
            }
        }
    
        chessBoardButton[selectedPiecePosition.getRow()][selectedPiecePosition.getColumn()].setBackground(Color.LIGHT_GRAY);
    }

    //Tang Jin Wei
    public void showMove(List<Position> movePositionList){
        for(Position position : movePositionList) {
            if(chessBoardButton[position.getRow()][position.getColumn()].getIcon() != null){
                chessBoardButton[position.getRow()][position.getColumn()].setBackground(new Color(255, 95, 95));
            }
            else{
                chessBoardButton[position.getRow()][position.getColumn()].setBackground(new Color(173, 216, 230));
            }
        }
    }

    //Tang Jin Wei
    public void sunCaptureHighlight(Position sunCapturePosition){
        chessBoardButton[sunCapturePosition.getRow()][sunCapturePosition.getColumn()].setBackground(new Color(179, 0, 0));  
    }    
}