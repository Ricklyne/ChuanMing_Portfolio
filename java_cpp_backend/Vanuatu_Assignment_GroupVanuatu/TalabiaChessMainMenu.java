import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

//A Main Menu for the Talabia Chess Game
public class TalabiaChessMainMenu extends JFrame {
    private JLabel MainMenuLabel;
    private JButton NewGame = new JButton("New Game");
    private JButton LoadGame = new JButton("Load Game");
    private JButton Quit = new JButton("Quit");

    //Soh Wei Jun, Wong Wei Han
    public TalabiaChessMainMenu() {
        super("Talabia Chess Main Menu");
        setContentPane(createContentPane());
        setLayout(new GridLayout(2, 1));

        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        MainMenuLabel = new JLabel("Talabia Chess");
        MainMenuLabel.setFont(new Font("Arial", Font.BOLD, 50));
        MainMenuLabel.setForeground(new Color(102,0,0));
        labelPanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 0, 0));
        labelPanel.add(MainMenuLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel innerPanel = new JPanel(new GridLayout(3,1, 0, 30));
 
        NewGame.setFont(new Font("Arial", Font.BOLD, 24));
        NewGame.setPreferredSize(new Dimension(300, 70));
        NewGame.setBackground(new Color(160,160,160));
        innerPanel.add(NewGame);

        LoadGame.setFont(new Font("Arial", Font.BOLD, 24));
        LoadGame.setPreferredSize(new Dimension(300, 70));
        LoadGame.setBackground(new Color(160,160,160));
        innerPanel.add(LoadGame);
        
        labelPanel.setBackground(new Color(255,255,255,0));
        buttonPanel.setBackground(new Color(255,255,255,0));
        innerPanel.setBackground(new Color(255,255,255,0));
        
        Quit.setFont(new Font("Arial", Font.BOLD, 24));
        Quit.setPreferredSize(new Dimension(300, 70));
        Quit.setBackground(new Color(160,160,160));
        innerPanel.add(Quit);
        buttonPanel.add(innerPanel);
        
        add(labelPanel);
        add(buttonPanel);

        createNewGame();
        loadPreviousGame();
        quitGame();
        
        setMinimumSize(new Dimension(850,750));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    //Soh Wei Jun
    public void createNewGame(){
        NewGame.addActionListener(new NewGame());
    }

    //All people
    public void loadPreviousGame(){
        LoadGame.addActionListener(new LoadGame());
    }

    //Soh Wei Jun
    public void quitGame(){
        Quit.addActionListener(new Quit());
    }

    //Wong Wei Han
    private JPanel createContentPane() {
        JPanel contentPane = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                Image img = new ImageIcon("image/BackgroundChess.jpeg").getImage();
                g2d.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), this);
            }
        };
        contentPane.setLayout(new BorderLayout());
        return contentPane;
    }

    //Soh Wei Jun
    public static void main(String[] args) {
        new TalabiaChessMainMenu();
    }

    //Soh Wei Jun
    private class NewGame implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("New Game Button Clicked");
            JOptionPane.showMessageDialog(null, "Have Fun !");
                dispose();
                new Game();
            };
    }

    //All people
    private class LoadGame implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Load Game Button Clicked");
            Boolean isLoadButtonClicked = true;
            JOptionPane.showMessageDialog(null, "Here is where you left off !");
                dispose();
                new Game(isLoadButtonClicked);
            };
    }

    //Soh Wei Jun
    private class Quit implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Quit Button Clicked");
            int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "Quit game", JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Thanks for playing !");
                dispose();
            }
            else{
                JOptionPane.showMessageDialog(null, "Quit canceled!");
            }
        }
    }
}
