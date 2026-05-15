package breakblocks.view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import static breakblocks.view.ConstantsView.*;
import static breakblocks.view.View.getView;
import static breakblocks.view.View.getLogic;


public class NewGameView implements GenericGUI{
    @FXML
    private AnchorPane window;
    @FXML
    private ImageView background1;
    @FXML
    private Rectangle gameTitleBackground,backgroundName,backgroundColor;
    @FXML
    private Text gameTitle,nameText,colorText;
    @FXML
    private Button mainMenuButton,newGameButton;
    @FXML
    private Label errorMessage;
    @FXML
    private TextField insertNickname;
    @FXML
    private ComboBox<String> insertColor;

    @FXML
    void goToMainMenu(){
        getView().changeRoot(MAIN_MENU);
    }

    @FXML
    void startGame() {
        // Verifica se nickname e colore sono stati inseriti e li salva
        String nickname = insertNickname.getText();
        String colorShuttle = insertColor.getValue();

        if (nickname == null || nickname.isBlank()) {
            getView().playErrorSFX();
            // Mostra un messaggio di errore per il nickname
            errorMessage.setText("Errore: il nickname non può essere vuoto.");
            return; // Esce dal metodo senza avviare il gioco
        }

        if (colorShuttle == null || colorShuttle.equals("Scegli un colore")) {
            // Mostra un messaggio di errore per il colore
            getView().playErrorSFX();
            errorMessage.setText("Errore: il Colore non può essere vuoto.");
            return; // Esce dal metodo senza avviare il gioco
        }
        errorMessage.setText(" ");

        // Salva i dati solo se entrambi i campi sono validi
        saveData(nickname, colorShuttle);

        //Passo un oggetto gameLogic tramite l'interfaccia Ilogic
        getLogic().createGameLogic();

        // Cambia schermata
        getView().changeRoot(GAME_VIEW);
    }

    @FXML
    void saveData(String nickname,String colorShuttle){
        getLogic().setPlayerName(nickname);
        getLogic().setColorShuttle(colorShuttle);
    }

    @Override
    public void initialize() {
        // Aggiunta delle opzioni alla ComboBox(chiamata insertColor)
        insertColor.getItems().addAll("Nero", "Bianco", "Bordoux", "Viola");
        // Impostazione del testo predefinito della comboBox
        insertColor.setValue("Scegli un colore");
    }
}//end class
