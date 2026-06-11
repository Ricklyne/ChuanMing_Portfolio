//Tang Jin Wei, create a Talabia Chess Game
public class Game {
    public Game(){
        Model model = new Model();
        View view = new View();

        Controller controller = new Controller(model, view);
    }

    public Game(boolean isLoadButtonClicked){
        Model model = new Model();
        View view = new View();

        Controller controller = new Controller(model, view);
        controller.loadGame();
        if (model.checkSun(model.getEnemyPiecesMoveLists()) != null) {
            view.sunCaptureHighlight(model.checkSun(model.getEnemyPiecesMoveLists()));
            view.playSunCheckSound();
        }
    }
}
