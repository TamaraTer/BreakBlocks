package breakblocks.view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import static breakblocks.view.ConstantsView.*;
import static breakblocks.view.View.getView;

//Definiamo tutti gli oggetti presenti nella schermata del tutorial
public class TutorialView implements GenericGUI{
    @FXML
    private AnchorPane window;
    @FXML
    private ImageView background1;
    @FXML
    private Rectangle gameTitleBackground, backgroundText;
    @FXML
    private Text gameTitle,text1,text2, text3,text4,text5,text6;
    @FXML
    private Button mainMenuButton;

    @FXML
    void goToMainMenu(){
        getView().changeRoot(MAIN_MENU);
    }

    @Override
    public void initialize() {
    }
}





