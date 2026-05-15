package breakblocks.view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;

public class PopUpScreen{

    public static void setPopUpRectangle(Rectangle popUpRectangle) {
        popUpRectangle.setVisible(false);
    }

    public static void setVisiblePopUpRectangle(Rectangle popUpRectangle) {
        popUpRectangle.setVisible(true);
    }

    public static void setMainButton(Button MainButton) {
        MainButton.setVisible(false);
    }

    public static void setVisibleMainButton(Button MainButton) {
        MainButton.setVisible(true);
    }

    public static void setNextLevelButton(Button nextLevelButton) {
        nextLevelButton.setVisible(false);
    }

    public static void setVisibleNextLevelButton(Button nextLevelButton) {
        nextLevelButton.setVisible(true);

    }

    public static void setResultLabel(Label resultLabel) {
        resultLabel.setVisible(false);
    }

    public static void setPopUpVictoryPane(AnchorPane victoryPane) {
        victoryPane.setVisible(false);
    }

    public static void setVisiblePopUpVictoryPane(AnchorPane victoryPane) {
        victoryPane.setVisible(true);
    }


    public static void setVictoryResultLabel(Label resultLabel) {
        resultLabel.setVisible(true);
        resultLabel.setText("COMPLIMENTI, LIVELLO COMPLETATO");
    }

    public static void setLostResultLabel(Label resultLabel) {
        resultLabel.setVisible(true);
        resultLabel.setText("PECCATO, HAI PERSO");
    }

    public static void setFinalVictoryLabel(Label resultFinalLabel){
        resultFinalLabel.setVisible(true);
        resultFinalLabel.setText("HAI VINTO!");
    }

}//end class
