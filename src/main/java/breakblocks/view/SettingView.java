package breakblocks.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.control.Slider;

import static breakblocks.view.ConstantsView.*;
import static breakblocks.view.View.getLogic;
import static breakblocks.view.View.getView;

public class SettingView implements GenericGUI {
    @FXML
    private AnchorPane window;
    @FXML
    private ImageView background1;
    @FXML
    private Rectangle gameTitleBackground, musicBackground;
    @FXML
    private Text gameTitle, effectText, musicText;
    @FXML
    private Rectangle effectBackground;
    @FXML
    private Slider musicSlider, sFXSlider;
    @FXML
    private CheckBox musicCheck, sFXCheck;
    @FXML
    private Button mainMenuButton, applyButton;

    @FXML
    void goToMainMenu(){
           getView().changeRoot(MAIN_MENU);
       }

    @FXML
    void muteMusic(javafx.event.ActionEvent event) {
        musicSlider.setDisable(musicCheck.isSelected());
        if (musicCheck.isSelected())
            getView().stopMusic();
        else getView().playMusic();
        applyButton.setDisable(false);
    }

    @FXML
    void muteSFX(ActionEvent event) {
        sFXSlider.setDisable(sFXCheck.isSelected());
        applyButton.setDisable(false);
    }

    public void loadSettings() {
        //prende le impostazioni di default e imposta di conseguenza il menu
        boolean muteMusic = getLogic().getSetting("Audio", "muteMusic", boolean.class);
        boolean muteSFX = getLogic().getSetting("Audio", "muteSFX", boolean.class);
        musicCheck.setSelected(muteMusic);
        sFXCheck.setSelected(muteSFX);
        musicSlider.setValue(getLogic().getSetting("Audio", "musicVolume", int.class));
        musicSlider.setDisable(muteMusic);
        sFXSlider.setValue(getLogic().getSetting("Audio", "soundFXVolume", int.class));
        sFXSlider.setDisable(muteSFX);
        // Dice allo slider di controllare quando cambiano i valori
        musicSlider.valueProperty().addListener((obs, oldVal, newVal) -> checkVolumeChanges(newVal, MUSIC_VOLUME));
        sFXSlider.valueProperty().addListener((obs, oldVal, newVal) -> checkVolumeChanges(newVal, SFX_VOLUME));
    }

    //Questo metodo in base al valore ovvero Music o SFX va a prendere l'impostazione giusta o il valore
    private void checkVolumeChanges(Number value, int whichSlider) {
        int savedValue = 0;
        int sliderValue = (int)(value.doubleValue());
        switch (whichSlider) {
            case MUSIC_VOLUME:
                savedValue = getLogic().getSetting("Audio", "musicVolume", int.class);
                getView().setMusicVolume(MUSIC_VOLUME, value.doubleValue()/100);
                break;
            case SFX_VOLUME:
                savedValue = getLogic().getSetting("Audio", "soundFXVolume", int.class);
                getView().setSFXVolume(SFX_VOLUME,value.doubleValue()/100);
                break;
        }
        if (savedValue != sliderValue)
            applyButton.setDisable(false);
    }

    public void applySettings() {
        getLogic().setSetting("Audio", "musicVolume",(int) musicSlider.getValue());
        getLogic().setSetting("Audio", "soundFXVolume",(int) sFXSlider.getValue());
        getLogic().setSetting("Audio", "muteMusic",musicCheck.isSelected());
        getLogic().setSetting("Audio", "muteSFX",sFXCheck.isSelected());
        getLogic().applySettingsChanges();
        applyButton.setDisable(true);
    }

    @Override
    public void initialize() {
        loadSettings();
    }
}//end class



