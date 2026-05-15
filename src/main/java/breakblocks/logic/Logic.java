package breakblocks.logic;

import breakblocks.view.IView;

//E' UNA CLASSE VISIBILE DA TUTTI GLI ALTRI PACKAGE CHE SI OCCUPA DELLA PARTE LOGICA

public class Logic implements ILogic{
    private static IView view;
    private static Logic logic;

    /*creo un oggetto gameLogic per poter richiamare la classe all'avvio della partita tramite interfaccia
    viene richiamato dai metodi sottostanti senza usare il casting*/
    public GameLogic gameLogic;

    //Variabile di istanza memorizza la directory di lavoro
    public String appDirectory;

    //Creo un oggetto settings della Classe responsabile della gestione delle impostazioni
    public SettingsLogic settings;

    //E' un metodo che restituisce l'istanza della vista
    public static IView getView(){
        return view ;
    }

    //E' un metodo che consente di impostare l'istanza grafica, collega la logica alla grafica
    public static void setView(IView iview){
        Logic.view=iview;
    }

    //E' un metodo che restituisce l'istanza di logic
    public static Logic getLogic(){
        return logic;
    }

    //E' un metodo che crea l'istanza logica e invoca il programma initializeProgramLogic()
    public static void createLogic(){
        Logic.logic=new Logic();
        logic.initializeProgramLogic();
    }

    //Metodo per inizializzare le impostazioni fondamentali per l'app
    public void initializeProgramLogic() {
        appDirectory = System.getProperty("user.dir");
        settings = new SettingsLogic();
    }

    //Metodo per impostare valori di configurazione
   public void setSetting(String section, String setting, Object value) {
        settings.setSetting(section, setting, value);
    }

    public <T> T getSetting (String section, String setting, Class<T> whichClass) {
        return settings.getSetting(section, setting, whichClass);
    }

    //restituisce la directory corrente di lavoro
    public String getAppDirectory(){
        return appDirectory;
    }


    //L'interfaccia accederà a questi metodi quando vengono dal view
    public void setPlayerName(String nickname){
       PlayerChoose.setPlayerName(nickname);
    }

    public void setColorShuttle(String colorShuttle) {
        PlayerChoose.setColorShuttle(colorShuttle);
    }

    public String getColorShuttle(){
        return PlayerChoose.getColorShuttle();
    }

    public String getPlayerName(){
       return PlayerChoose.getPlayerName();
    }

//metodo per passare inizializzare un oggetto game Logic
    public void createGameLogic(){
       gameLogic=new GameLogic();
    }

    public int[][] getBrickMatrix(){
       return gameLogic.level.getBrickMatrix();
    }

    public String getLevelImage(){
        return gameLogic.level.getLevelImage();
    }

    public int getShuttleWidth(){
        return gameLogic.level.maxWidthShuttle;
    }

    public String formatTime(int seconds){
       return gameLogic.formatTime(seconds);
    }

    public void nextLevel(){
        gameLogic.nextLevel();
    }

    public int getTimeRemaining(){
        return  gameLogic.getTimeRemaining();
    }
    public int getLifeRemaining(){
        return  gameLogic.getLifeRemaining();
    }

    public void decrementTimeRemaining(){
        gameLogic.decrementTimeRemaining();
    }

    public void modifyLifeRemaining(int modify){
        gameLogic.modifyLifeRemaining(modify);
    }
    public void setVelocityX(double velocityX){
        gameLogic.setVelocityY(velocityX);
    }
    public void setVelocityY(double velocityY){
        gameLogic.setVelocityY(velocityY);
    }

    public void logicCollisionLeftSide(){
        CollisionLogic.logicCollisionLeftSide();;
    }
    public void logicCollisionRightSide(){
       CollisionLogic.logicCollisionRightSide();
    }
    public void logicCollisionTopSide(){
        CollisionLogic.logicCollisionTopSide();
    }
    public void logicCollisionBottomSide(){
        CollisionLogic.logicCollisionBottomSide();
    }

    public void logicCollisionRightShuttle(){
        CollisionLogic.logicCollisionRightShuttle();
    }
    public void logicCollisionTopShuttle(double hitPosition, double constantSpeed){
        CollisionLogic.logicCollisionTopShuttle( hitPosition, constantSpeed);
    }
    public void logicCollisionLeftShuttle(){
        CollisionLogic.logicCollisionLeftShuttle();
    }

    public void logicCollisionBrickLeft(){
        CollisionLogic.logicCollisionBrickLeft();
    }

    public void logicCollisionBrickRight(){
        CollisionLogic.logicCollisionBrickRight();
    }

    public void logicCollisionBrickTop(){
        CollisionLogic.logicCollisionBrickTop();
    }

    public void logicCollisionBrickBottom(){
        CollisionLogic.logicCollisionBrickBottom();
    }

    //metodi per gestire la logica della matrice
    public void damageBrick(int row, int col){
        gameLogic.damageBrick(row, col);
    }

    public void destroyedBrick(int row, int col){
        gameLogic.destroyedBrick(row, col);
    }

    @Override
    public void setUpSavedGame() {
        (gameLogic).setUpSavedGame(SaveGame.readSaveGame());
    }

    public void writeSaveFile(){
        SaveGame.writeSaveFile();
    }

    public void applySettingsChanges(){
      settings.applySettingsChanges();
    }

    public boolean isLastLevel(){
        return gameLogic.isLastLevel();
    }

    public boolean checkIfNoBrick(int row, int col) {
       return gameLogic.checkIfNoBrick(row, col);
   }

}//end class