package breakblocks.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.nio.file.Files;
import java.nio.file.Path;

import static breakblocks.view.View.*;
import static breakblocks.view.ConstantsView.*;

public class MainMenu implements GenericGUI{
    @FXML
    private AnchorPane window;
    @FXML
    private ImageView background1;
    @FXML
    private Rectangle gameTitleBackground;
    @FXML
    private Text gameTitle;
    @FXML
    private Button newGameButton;
    @FXML
    private Button tutorialButton;
    @FXML
    private Button settingsButton;
    @FXML
    private Button loadGameButton;
    @FXML
    private Button exitGameButton;


    @FXML
    void closeButtonAction() {
        App.getStage().close();
    }

    @FXML
    void openTutorial(){
        getView().changeRoot(TUTORIAL);
    }

    @FXML
    void openSettings(){
        getView().changeRoot(SETTINGS);
    }

    @FXML
    void newGame(){
        getView().changeRoot(NEW_GAME);
    }

    @FXML
    void loadGame(ActionEvent event) {
        getLogic().createGameLogic();
        getLogic().setUpSavedGame();
        getView().changeRoot(GAME_VIEW);
    }

    @Override
    public void initialize() {
        if (Files.exists(Path.of("./save.json"))) {
            loadGameButton.setDisable(false);
        } else {
            loadGameButton.setDisable(true);
        }
        // musica
        if (!getLogic().getSetting("Audio", "muteMusic", boolean.class)) {
            getView().playMusic();
        }
    }//chiude inizializzare

}//end class
