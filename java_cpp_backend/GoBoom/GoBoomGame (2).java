import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
//import java.io.BufferedWriter;
//import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class GoBoomGame {
    public static final String[] suit = {"C", "D", "H", "S"}; // c = Club, d = Diamond, h = Heart , s = Spade 
    public static final String[] rank = {"A","2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"}; //J = Jack, Q = Queen, K = King, A = Ace
    
    private static Set<String> deck = new HashSet<>();
    private static Set<String> remainingdeck = new HashSet<>();
    
    private ArrayList<String> p1 = new ArrayList<>(); // Player 1
    private ArrayList<Integer> valueofp1 = new ArrayList<>();
    private ArrayList<String> p2 = new ArrayList<>(); // Player 2
    private ArrayList<Integer> valueofp2 = new ArrayList<>(); 
    private ArrayList<String> p3 = new ArrayList<>(); // Player 3
    private ArrayList<Integer> valueofp3 = new ArrayList<>(); 
    private ArrayList<String> p4 = new ArrayList<>(); // Player 4
    private ArrayList<Integer> valueofp4 = new ArrayList<>(); 
    private ArrayList<String> center = new ArrayList<>(); // Center card
    private int trickNum =1; 
    private String currentPlayer;
    private int p1Score = 0;
    private int p2Score = 0;
    private int p3Score = 0;
    private int p4Score = 0;
    private String GameWinner;
    private String RoundWinner;
    private String leadCard;
    private String p1ChosenCard = "";
    private String p2ChosenCard = "";
    private String p3ChosenCard = "";
    private String p4ChosenCard = "";
    private int p1ChosenCardValue;
    private int p2ChosenCardValue;
    private int p3ChosenCardValue;
    private int p4ChosenCardValue;
    private int centercardvalue;
    private int p1CardValue;
    private ArrayList<Integer> PlayersTurn = new ArrayList<>();

    private static int cardValue(String card) {
        String value = card.substring(1);

         if (value.equals("J")) {
            return 11; //+ suitValue;
        } else if (value.equals("Q")) {
            return 12; //+ suitValue;
        } else if (value.equals("K")) {
            return 13; //+ suitValue;
        } else if (value.equals("A")) {
            return 1; //+ suitValue;
        } else {
            return Integer.parseInt(value);} 
    }

    
    public void generateDeck() {
        for (int i = 0; i < suit.length; i++) {
            for (int j = 0; j < rank.length; j++) {
                deck.add(suit[i] + rank[j]);
            }
        }
    }
    

    
    public String getDeck() {
        StringBuilder sb = new StringBuilder();
        for (String card : deck) {
            sb.append(card).append(" ");
        }
        return sb.toString();
    }
    

    public Integer getDeckSize() {
        StringBuilder sb = new StringBuilder();
        for (String card : deck) {
            sb.append(card).append(" ");
        }
        return deck.size();
    }

    public Integer getPlayer1Size(){
        StringBuilder sb = new StringBuilder();
        for (String card : deck) {
            sb.append(card).append(" ");
        }
        return p1.size();
    }

    public Integer getPlayer2Size(){
        StringBuilder sb = new StringBuilder();
        for (String card : deck) {
            sb.append(card).append(" ");
        }
        return p2.size();
    }

    public Integer getPlayer3Size(){
        StringBuilder sb = new StringBuilder();
        for (String card : deck) {
            sb.append(card).append(" ");
        }
        return p3.size();
    }

    public Integer getPlayer4Size(){
        StringBuilder sb = new StringBuilder();
        for (String card : deck) {
            sb.append(card).append(" ");
        }
        return p4.size();
    }

    //public void shuffleDeck() {
      //  Collections.shuffle(deck);

      public void shuffleDeck() {
        List<String> shuffledDeck = new ArrayList<>(deck);
        Collections.shuffle(shuffledDeck);
        deck = new LinkedHashSet<>(shuffledDeck);
    
        center.add(deck.iterator().next());
        deck.remove(center.get(0));
    
        int index = 0;
        for (String card : deck) {
            if (index % 4 == 1 && p2.size() < 7) {
                p2.add(card);
            } else if (index % 4 == 2 && p3.size() < 7) {
                p3.add(card);
            } else if (index % 4 == 3 && p4.size() < 7) {
                p4.add(card);
            } else if (index % 4 == 0 && p1.size() < 7) {
                p1.add(card);
            } else {
                remainingdeck.add(card);
            }
            index++;
        }
    }
    

    public void WhoWinTrick() { //Who wins the trick
        p1ChosenCardValue = cardValue(p1ChosenCard);
        p2ChosenCardValue = cardValue(p2ChosenCard);
        p3ChosenCardValue = cardValue(p3ChosenCard);
        p4ChosenCardValue = cardValue(p4ChosenCard);
        centercardvalue = cardValue(center.get(0));

        for (int i = 0; i < PlayersTurn.size(); i++){
            if (p1ChosenCardValue >= p2ChosenCardValue && p1ChosenCardValue >= p3ChosenCardValue && p1ChosenCardValue >= p4ChosenCardValue || PlayersTurn.get(i) % 4 == 0 && p1ChosenCardValue <= centercardvalue && p2ChosenCardValue <= centercardvalue && p3ChosenCardValue <= centercardvalue && p4ChosenCardValue <= centercardvalue){
                System.out.println("Player 1 wins the trick");
                //p1Score += 1;
                
                currentPlayer = "Player1";
            }
            else if (p2ChosenCardValue >= p1ChosenCardValue && p2ChosenCardValue >= p3ChosenCardValue && p2ChosenCardValue >= p4ChosenCardValue || PlayersTurn.get(i) % 4 == 1 && p1ChosenCardValue <= centercardvalue && p2ChosenCardValue <= centercardvalue && p3ChosenCardValue <= centercardvalue && p4ChosenCardValue <= centercardvalue){
                System.out.println("Player 2 wins the trick");
                //p2Score += 1;
                currentPlayer = "Player2";
            }
            else if (p3ChosenCardValue >= p2ChosenCardValue && p3ChosenCardValue >= p1ChosenCardValue && p3ChosenCardValue >= p4ChosenCardValue || PlayersTurn.get(i) % 4 == 2 && p1ChosenCardValue <= centercardvalue && p2ChosenCardValue <= centercardvalue && p3ChosenCardValue <= centercardvalue && p4ChosenCardValue <= centercardvalue){
                System.out.println("Player 3 wins the trick");
                //p3Score += 1;
                currentPlayer = "Player3";
            }
            else if (p4ChosenCardValue >= p2ChosenCardValue && p4ChosenCardValue >= p3ChosenCardValue && p4ChosenCardValue >= p1ChosenCardValue || PlayersTurn.get(i) % 4 == 3 && p1ChosenCardValue <= centercardvalue && p2ChosenCardValue <= centercardvalue && p3ChosenCardValue <= centercardvalue && p4ChosenCardValue <= centercardvalue){
                System.out.println("Player 4 wins the trick");
                //p4Score += 1;
                currentPlayer = "Player4";
            }
            System.out.println("End Trick #" + trickNum++);
        }
        
    }

    //public static int TrickNumIncrease(int trickNum) {
        //trickNum++;
     //   return trickNum+1 ;
   // }

    public void gameScreen() { // Game Screen
        //System.out.println("Trick #" + trickNum++);
        System.out.println("Player1: " + p1.toString());
        System.out.println("Player2: " + p2.toString());
        System.out.println("Player3: " + p3.toString());
        System.out.println("Player4: " + p4.toString());
        System.out.println("Center :" + center.toString());
        System.out.println("Deck   :" + remainingdeck.toString());
        //System.out.println("Score: Player1 = " + p1Score + " | Player2 = " + p2Score + " | Player3 = " + p3Score + " | Player4 = " + p4Score);
        System.out.println("Turn : " + currentPlayer);
    }

   

    public void drawCard() {
        if (remainingdeck.isEmpty()) {
            // If the remaining deck is empty, the current player should be asked if they want to skip their turn
            System.out.println("Remaining deck exhausted, click 'S' to skip the turn or any button to remain the turn:");
            Scanner scanner = new Scanner(System.in);
            String userInput = scanner.nextLine();
    
            if (userInput.equalsIgnoreCase("S")) {
                switch (currentPlayer) {
                    case "Player1":
                        currentPlayer = "Player2";
                        break;
                    case "Player2":
                        currentPlayer = "Player3";
                        break;
                    case "Player3":
                        currentPlayer = "Player4";
                        break;
                    case "Player4":
                        currentPlayer = "Player1";
                        break;
                    default:
                        System.out.println("Invalid player.");
                        break;
                }
            } else {
                System.out.println("Turn Resumed. Please enter your card:");
                return;
            }
        } else {
            // If there are cards remaining in the deck, proceed with drawing a card for the current player
            String card = remainingdeck.iterator().next();
            remainingdeck.remove(card);
    
            switch (currentPlayer) {
                case "Player1":
                    p1.add(card);
                    break;
                case "Player2":
                    p2.add(card);
                    break;
                case "Player3":
                    p3.add(card);
                    break;
                case "Player4":
                    p4.add(card);
                    break;
                default:
                    System.out.println("Invalid player.");
                    break;
            }
        }
    }
    
public void skipCard(){
    if (remainingdeck.isEmpty()) {
        // If the remaining deck is empty, the current player should be asked if they want to skip their turn
        //System.out.println("Remaining deck exhausted, click 'S' to skip the turn or any button to remain the turn:");
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();

        if (userInput.equalsIgnoreCase("S")) {
            switch (currentPlayer) {
                case "Player1":
                    currentPlayer = "Player2";
                    break;
                case "Player2":
                    currentPlayer = "Player3";
                    break;
                case "Player3":
                    currentPlayer = "Player4";
                    break;
                case "Player4":
                    currentPlayer = "Player1";
                    break;
                default:
                    System.out.println("Invalid player.");
                    break;
            }
        } else {
            //System.out.println("Turn Resumed. Please enter your card:");
            return;
        }
    } else {
        // If there are cards remaining in the deck, proceed with drawing a card for the current player
        System.out.println("Skip is not allowed. Please enter 'D' for draw card if you do not have any match card.");
        String card = remainingdeck.iterator().next();
        remainingdeck.remove(card);
       
        switch (currentPlayer) {
            case "Player1":
                p1.add(card);
                break;
            case "Player2":
                p2.add(card);
                break;
            case "Player3":
                p3.add(card);
                break;
            case "Player4":
                p4.add(card);
                break;
            default:
                System.out.println("Invalid player.");
                break;
        }
    }
    }


    

    public Boolean validateCardUser(String input) { //Validate whether the player has the card from the input
        Boolean cardStatus = false;
        String inputUpper = input.toUpperCase(); //convert to upper case

        switch(currentPlayer) {
            case "Player1" :
                if (p1.contains(input)) {
                    cardStatus = true;
                }
                break;
            case "Player2" :
                if (p2.contains(input)) {
                    cardStatus = true;
                }
                break;
            case "Player3" :
                if (p3.contains(input)) {
                    cardStatus = true;
                }
                break;
            case "Player4" :
                if (p4.contains(input)) {
                    cardStatus = true;
                }
                break;
        }
        return cardStatus;
    }

    public Boolean validateCardCenter(String input) { //Validate whether the center's suit or rank matches with input
        String suit = input.substring(0, 1);
        String rank = input.substring(1);
        leadCard = center.get(0);
        Boolean cardStatus = false;
        String inputUpper = input.toUpperCase(); //convert to upper case

        for (int i = 0; i < center.size(); i++) {
            if (center.get(i).contains(suit)){
                cardStatus = true;
            } else if (center.get(i).contains(rank)) {
                cardStatus = true;
            }
        }
        return cardStatus;
    }

    public void followCard(String input) { // Add the user input card into the center, removes the card from the player's hand and change turn to next player.
    String inputUpper = input.toUpperCase(); //convert to upper case
        switch (currentPlayer) {
            case "Player1" :
                center.add(input);
                p1.remove(input);
                p1ChosenCard = input;
                currentPlayer = "Player2"; // Switch to next player
                break;
            case "Player2" :
                center.add(input);
                p2.remove(input);
                p2ChosenCard = input;
                currentPlayer = "Player3"; // Switch to next player
                break;
            case "Player3" :
                center.add(input);
                p3.remove(input);
                p3ChosenCard = input;
                currentPlayer = "Player4"; // Switch to next player
                break;
            case "Player4" :
                center.add(input);
                p4.remove(input);
                p4ChosenCard = input;
                currentPlayer = "Player1"; // Switch to next player
                break;
        }
    }

    public int getCenterSize() {
        return center.size();
    }
    

    public void rankToValue() { //convering rank to values

    }

    public Boolean playerNoCardStatus() { // Checks if each player has NOT chosen a card yet
        Boolean cardStatus = true;

        if (!p1ChosenCard.isBlank() && !p2ChosenCard.isBlank() && !p3ChosenCard.isBlank() && !p4ChosenCard.isBlank()) { // FALSE when all 4 players has chosen a card
            cardStatus = false;
        }
        return cardStatus;
    }

    public void playerNoCardStatusClear(){
        p1ChosenCard = "";
        p2ChosenCard = "";
        p3ChosenCard = "";
        p4ChosenCard = "";
    }

    public void CenterClear(){
        center.clear();
    }

    public void ToEndTheGame() {
        if (p1.size() == 0){
            RoundWinner = "Player 1";
            System.out.println("ROUND END.");
            System.out.println(RoundWinner + " Wins this round!");
        }
        else if (p2.size() == 0){
            RoundWinner = "Player 2";
            System.out.println("ROUND END.");
            System.out.println(RoundWinner + " Wins this round!");
        }
        else if (p3.size() == 0){
            RoundWinner = "Player 3";
            System.out.println("ROUND END.");
            System.out.println(RoundWinner + " Wins this round!");
        }
        else if (p4.size() == 0){
            RoundWinner = "Player 4";
            System.out.println("ROUND END.");
            System.out.println(RoundWinner + " Wins this round!");
        }
        
    }

    

    

    public void setLeadCard() {
        leadCard = center.get(0);
    }
    
    public Boolean gameRound() { // Checks if any of the players has finished their cards
        Boolean gameStatus = true;
    System.out.println("Start Trick #"+trickNum);
        if (p1.size() == 0 || p2.size() == 0 || p3.size() == 0 || p4.size() == 0) {
            gameStatus = false;
        }
        return gameStatus;
    }
    
    public void currentPlayer() {
        if (center.get(0).contains("A") || center.get(0).contains("5") || center.get(0).contains("9") || center.get(0).contains("K")) {
            currentPlayer = "Player1";
            PlayersTurn.add(1);
        } else if (center.get(0).contains("2") || center.get(0).contains("6") || center.get(0).contains("10")) { 
            currentPlayer = "Player2";
            PlayersTurn.add(2);
        } else if (center.get(0).contains("3") || center.get(0).contains("7") || center.get(0).contains("J")) {
            currentPlayer = "Player3";
            PlayersTurn.add(3);
        } else if (center.get(0).contains("4") || center.get(0).contains("8") || center.get(0).contains("Q")) {
            currentPlayer = "Player4";
            PlayersTurn.add(4);
        }

    }

   
        public void saveGameData() {
            String filePath = "C:\\Users\\User\\Desktop\\goboom.txt";
    
            try {
                Path path = Paths.get(filePath);
                StringBuilder content = new StringBuilder();
                content.append("Player 1 : ").append(p1).append("\n");
                content.append("Player 2 : ").append(p2).append("\n");
                content.append("Player 3 : ").append(p3).append("\n");
                content.append("Player 4 : ").append(p4).append("\n");
                content.append("Player 1 Score: ").append(p1Score).append("\n");
                content.append("Player 2 Score: ").append(p2Score).append("\n");
                content.append("Player 3 Score: ").append(p3Score).append("\n");
                content.append("Player 4 Score: ").append(p4Score).append("\n");
                content.append("Current Player: ").append(currentPlayer).append("\n");
                content.append("Center Card: ").append(center).append("\n");
                content.append("Remaining deck: ").append(remainingdeck).append("\n");
                content.append("Trick Number: ").append(trickNum).append("\n");
                content.append("Game Winner: ").append(GameWinner).append("\n");
                content.append("Round Winner: ").append(RoundWinner).append("\n");
                content.append("Lead Card: ").append(leadCard).append("\n");
                content.append("Players Turn: ").append(PlayersTurn).append("\n");
                
    
                Files.write(path, content.toString().getBytes());
                System.out.println("Game data saved successfully.");
            } catch (IOException e) {
                System.out.println("An error occurred while saving the game data: " + e.getMessage());
            }
        }
    
        public void loadGameData() {
    String filePath = "C:\\Users\\User\\Desktop\\goboom.txt";

    try {
        Path path = Paths.get(filePath);
        List<String> lines = Files.readAllLines(path);

        for (String line : lines) {
            String[] parts = line.split(":");
            String key = parts[0].trim();
            String value = parts[1].trim();

            switch (key) {
                case "Player 1":
                    p1.clear(); // Clear previous cards
                    p1.addAll(Arrays.asList(value.substring(1, value.length() - 1).split(", ")));
                    break;
                case "Player 2":
                    p2.clear(); // Clear previous cards
                    p2.addAll(Arrays.asList(value.substring(1, value.length() - 1).split(", ")));
                    break;
                case "Player 3":
                    p3.clear(); // Clear previous cards
                    p3.addAll(Arrays.asList(value.substring(1, value.length() - 1).split(", ")));
                    break;
                case "Player 4":
                    p4.clear(); // Clear previous cards
                    p4.addAll(Arrays.asList(value.substring(1, value.length() - 1).split(", ")));
                    break;
                case "Player 1 Score":
                    p1Score = Integer.parseInt(value);
                    break;
                case "Player 2 Score":
                    p2Score = Integer.parseInt(value);
                    break;
                case "Player 3 Score":
                    p3Score = Integer.parseInt(value);
                    break;
                case "Player 4 Score":
                    p4Score = Integer.parseInt(value);
                    break;
                case "Current Player":
                    currentPlayer = value;
                    break;
                case "Center Card":
                     center.clear(); // Clear previous cards
                    center.addAll(Arrays.asList(value.substring(1, value.length() - 1).split(", ")));
                    break;
                case "Remaining deck":
                    remainingdeck.clear(); // Clear previous cards
                    remainingdeck.addAll(Arrays.asList(value.substring(1, value.length() - 1).split(", ")));
                    break;
                case "Trick Number":
                    trickNum = Integer.parseInt(value);
                    break;
                case "Game Winner":
                    GameWinner = value;
                    break;
                case "Round Winner":
                    RoundWinner = value;
                    break;
                case "Lead Card":
                    leadCard = value;
                    break;
                //case "Players Turn":
                  //  PlayersTurn.clear(); // Clear previous cards
                    //PlayersTurn.add(Integer.parseInt(value));
                    //PlayersTurn.add(Integer.parseInt(value.substring(1, value.length() - 1)));
                    //break;
                default:
                    // Handle unknown key or invalid data
                    break;
            }
        }

        System.out.println("Game data loaded successfully.");
    } catch (IOException e) {
        System.out.println("An error occurred while loading the game data: " + e.getMessage());
    }
}


            public void resetGame() {
    
    // Set player hands to default values
    p1 = new ArrayList<>();
    p2 = new ArrayList<>();
    p3 = new ArrayList<>();
    p4 = new ArrayList<>();

    // Set player scores to default values
    p1Score = 0;
    p2Score = 0;
    p3Score = 0;
    p4Score = 0;

    // Set current player to default value
    currentPlayer = "";

    // Set center card to default value
    center = new ArrayList<>();

    // Set remaining deck to default value
    remainingdeck = new HashSet<>();

    // Set trick number to default value
    trickNum = 0;

    // Set game winner and round winner to default values
    GameWinner = "";
    RoundWinner = "";

    // Set lead card to default value
    leadCard = "";

    // Set players turn to default value
    PlayersTurn = new ArrayList<>();

    System.out.println("Game Reset Successfully.");
}




        


        public void calculatePlayerSum() {
            //int sum = 0;
            System.out.println(" ----- Players Current Score ------");
            for (String card : p1) {
                String cardRank = card.substring(1); // Extract the rank from the card string
                int cardValue = 0;
                for (int i = 0; i < rank.length; i++) {
                    if (rank[i].equals(cardRank)) {
                        cardValue = i + 1; // Assign the numerical value of the rank
                        break;
                    }
                }
                p1Score += cardValue; // Add the card value to the sum
            }
            for (String card : p2) {
                String cardRank = card.substring(1); // Extract the rank from the card string
                int cardValue = 0;
                for (int i = 0; i < rank.length; i++) {
                    if (rank[i].equals(cardRank)) {
                        cardValue = i + 1; // Assign the numerical value of the rank
                        break;
                    }
                }
                p2Score += cardValue; // Add the card value to the sum
            }
            for (String card : p3) {
                String cardRank = card.substring(1); // Extract the rank from the card string
                int cardValue = 0;
                for (int i = 0; i < rank.length; i++) {
                    if (rank[i].equals(cardRank)) {
                        cardValue = i + 1; // Assign the numerical value of the rank
                        break;
                    }
                }
                p3Score += cardValue; // Add the card value to the sum
            }
            for (String card : p4) {
                String cardRank = card.substring(1); // Extract the rank from the card string
                int cardValue = 0;
                for (int i = 0; i < rank.length; i++) {
                    if (rank[i].equals(cardRank)) {
                        cardValue = i + 1; // Assign the numerical value of the rank
                        break;
                    }
                }
                p4Score += cardValue; // Add the card value to the sum
            }

            
            System.out.println("Player 1: " + p1Score);
            System.out.println("Player 2: " + p2Score);
            System.out.println("Player 3: " + p3Score);
            System.out.println("Player 4: " + p4Score);

            if (p1Score < p2Score && p1Score < p3Score && p1Score < p4Score){
                GameWinner = "Player 1";
                System.out.println(GameWinner + " Wins!");
            }
            else if (p2Score < p1Score && p2Score < p3Score && p2Score < p4Score){
                GameWinner = "Player 2";
                System.out.println(GameWinner + " Wins!");
            }
            else if (p3Score < p1Score && p3Score < p2Score && p3Score < p4Score){
                GameWinner = "Player 3";
                System.out.println(GameWinner + " Wins!");
            }
            else if (p4Score < p1Score && p4Score < p3Score && p4Score < p2Score){
                GameWinner = "Player 4";
                System.out.println(GameWinner + " Wins!");
            }
            else {
                GameWinner = "Draw!";
                System.out.println(GameWinner);
            }
            
        }

}