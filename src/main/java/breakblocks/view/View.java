package breakblocks.view;

import breakblocks.logic.ILogic;

//E' UNA CLASSE VISIBILE DA TUTTI GLI ALTRI PACKAGE CHE SI OCCUPA LA PARTE GRAFICA

public class View implements IView {
    private static ILogic logic;
    private static View view;

    //Serve per memorizzare la scena attuale
    public GenericGUI currentScene;
    public MusicPlayer musicController;

    //E' un metodo che restituisce l'istanza di logica (istruzioni da fare)
    public static ILogic getLogic() {
        return logic;
    }

    //E' un metodo che consente di impostare l'istanza logica, collega la grafica alla logica
    public static void setLogic(ILogic logic) {
        View.logic = logic;
    }

    //E' un metodo che restituisce l'istanza di grafica
    public static View getView() {
        return view;
    }

    //E' un metodo che crea l'istanza grafica e garantisce che ce ne sia solo
    public static void createView() {
        View.view = new View();
    }

    //E' un metodo che imposta la scena grafica attuale
    @Override
    public void setCurrentScene(GenericGUI scene) {
        currentScene = scene;
    }

    public void changeRoot (String newRoot){
        App.changeRoot(newRoot);
    }

    public void initializeObject(int[][] brickMatrix){
        if(currentScene instanceof GameView) {
            ((GameView) currentScene).initializeObject(brickMatrix);
        }
    }
    public void increaseLife(){
        if(currentScene instanceof GameView) {
            ((GameView) currentScene).increaseLife();
        }
    }

    public void repositionBall(){
        if(currentScene instanceof GameView) {
            ((GameView) currentScene).repositionBall();
        }
    }

    public void decrementLife(){
        if(currentScene instanceof GameView) {
            ((GameView) currentScene).decrementLife();
        }
    }

    public void setVelocityX(double velocityX) {
        if(currentScene instanceof GameView) {
            ((GameView) currentScene).ball.setVelocityX(velocityX);
        }
    }

    public void setVelocityY(double velocityY) {
        if(currentScene instanceof GameView) {
            ((GameView) currentScene).ball.setVelocityY(velocityY);
        }
    }

    public void initializeMusic() {
        musicController = new MusicPlayer();
        musicController.setMusicVolume(getLogic().getSetting("Audio", "musicVolume", int.class)/100.0);
        musicController.setSFXVolume(getLogic().getSetting("Audio", "soundFXVolume", int.class)/100.0);
    }

    public void playMusic(){
        musicController.playMusic();
    }

    public void stopMusic(){
        musicController.stopMusic();
    }

    public void playErrorSFX() {
        musicController.playErrorSFX();
    }

    public void playWinSFX() {
        musicController.playWinSFX();
    }

    public void playLostSFX() {
        musicController.playLostSFX();
    }

    public void playIncreaseLifeSFX() {
        musicController.playIncreaseLifeSFX();
    }

    public void playFinalChampionsSFX() {
        musicController.playFinalChampionsSFX();
    }

    public void stopFinalChampionsSFX(){
        musicController.stopFinalChampionsSFX();
    }

    public void setMusicVolume(int whichVolume, double value) {
        musicController.setMusicVolume(value);
    }

    public void setSFXVolume(int whichVolume, double value) {
        musicController.setSFXVolume(value);
    }

}//end class