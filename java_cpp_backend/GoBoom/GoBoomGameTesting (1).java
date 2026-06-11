import java.util.Scanner;
public class GoBoomGameTesting {
   public static void main(String[] args) {
      Scanner input = new Scanner (System.in);
      String inputLine = "> ";

      System.out.println("S - Start the game");
      System.out.println("X - Exit the game");
      System.out.print(inputLine);
      String userInput = input.nextLine();

      do {
         switch (userInput.toUpperCase()) {
            case "S" :
               GoBoomGame start = new GoBoomGame();
               

               start.generateDeck();
               start.shuffleDeck();
               start.currentPlayer();
               start.gameScreen();  
               
               System.out.println("COMMAND:'D'= Draw Card,'S'= Skip Turn, 'X'= Exit Game, 'A'= Save Game, 'R'= Reset Game, 'L'= Load Game ");

               while (start.gameRound()) { 
                  while (start.playerNoCardStatus()) {
                     System.out.print(inputLine);
                     userInput = input.nextLine();

                     if (userInput.equalsIgnoreCase("D")) {
                        start.drawCard();
                        start.gameScreen();
                     } else if (userInput.equalsIgnoreCase("S") ) {
                        start.skipCard();
                        start.gameScreen();
                     } else if (userInput.equalsIgnoreCase("X") ) {
                        System.out.println("Game Over, Thank you for Playing!");
                        System.exit(0);

                     } else if (userInput.equalsIgnoreCase("A") ) {
                        start.saveGameData();
                        start.gameScreen();
                     }  else if (userInput.equalsIgnoreCase("L") ) {
                        start.loadGameData();
                        start.gameScreen();
                     }  else if (userInput.equalsIgnoreCase("R") ) {
                         start.resetGame();
                          new GoBoomGame();
               

               start.generateDeck();
               start.shuffleDeck();
               start.currentPlayer();
                         start.gameScreen();
                        
                     }else if (userInput.length() == 2||userInput.length()==3) { 
                        if (start.getCenterSize() == 0) { // 
                           if (start.validateCardUser(userInput.toUpperCase())) { 
                              start.followCard(userInput.toUpperCase());
                              start.setLeadCard();
                              start.gameScreen(); 
                           } else { 
                           System.out.println("Invalid Input. You don't have this card in your hand!");
                           System.out.println("Please enter an existed card or valid command.");
                           System.out.println("COMMAND:'D'= Draw Card,'S'= Skip Turn, 'X'= Exit Game, 'A'= Save Game, 'R'= Reset Game, 'L'= Load Game ");
                           }

                        } else { 
                           if (start.validateCardUser(userInput.toUpperCase()) && start.validateCardCenter(userInput.toUpperCase())) { 
                              start.followCard(userInput.toUpperCase()); 
                              start.gameScreen(); 
                           } else {
                           System.out.println("Ivalid Input or It doesn't match with the Lead Card!");
                           System.out.println("Please enter a match card or valid input.");
                           System.out.println("COMMAND:'D'= Draw Card,'S'= Skip Turn, 'X'= Exit Game, 'A'= Save Game, 'R'= Reset Game, 'L'= Load Game");
                           }
                        }

                     } else {
                        System.out.println("Invalid Input.");
                        System.out.println("Please enter an existed card or valid command.");
                           System.out.println("COMMAND:'D'= Draw Card,'S'= Skip Turn, 'X'= Exit Game, 'A'= Save Game, 'R'= Reset Game, 'L'= Load Game");
                     }
                  }
  
                  start.WhoWinTrick(); 
                  System.out.println("");
                  start.playerNoCardStatusClear();
                  start.CenterClear();
                  
                  start.gameScreen();
                 
                  System.out.println();
                  
               }
               start.ToEndTheGame();
               start.calculatePlayerSum();
             

            case "x" : 
               System.exit(0);
               break;
            default :
               System.out.println("Invalid input, please try again.");
         }
         System.out.print(inputLine);
         userInput = input.nextLine();
      }
      while (userInput != "x");

      input.close();
   } 
}
