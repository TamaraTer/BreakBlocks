package breakblocks.logic;

//E' LA CLASSE DUALE DI GAMEVIEW CHE SI OCCUPA DI TUTTI I RAGIONAMENTI LOGICI DA FARE DURANTE UNA PARTITA

import static breakblocks.logic.Logic.getLogic;
import static breakblocks.logic.Logic.getView;

public class GameLogic {
    int timeRemaining;
    int lifeRemaining;
    int maxLenghtShuttle;
    Level level=new FirstLevelLoader();//passiamo il primo livello da caricare

    //Creo delle variabili per salvare le caratteristiche della palla
    double ballVelocityX;
    double ballVelocityY;

    public GameLogic(){
        level=level.getNextLevel();
        timeRemaining=level.maxTime;
        lifeRemaining=level.maxLife;
        maxLenghtShuttle=level.maxWidthShuttle;
    }

    //Metodo per convertire i secondi nel formato minuti e secondi
    protected String formatTime(int seconds) {
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return String.format("%02d:%02d", minutes, remainingSeconds); // Formato MM:SS
    }

    public void nextLevel(){
        level=level.getNextLevel();
        getView().initializeObject(level.getBrickMatrix());
        timeRemaining=level.maxTime;
    }

    //Metodi per tenere conto del tempo e delle vite
    public int getTimeRemaining(){
        return  timeRemaining;
    }
    public int getLifeRemaining(){
        return  lifeRemaining;
    }

    public void decrementTimeRemaining(){
        timeRemaining --;
    }

    public void modifyLifeRemaining(int modify){
        lifeRemaining=lifeRemaining+modify;
    }

    //creo dei metodi per salvare nelle variabili logiche il valore che gli passo dalla grafica dopo aver settato la pallina
    public void setVelocityY(double velocityY){
        this.ballVelocityY=velocityY;
    }
    public void setVelocityX(double velocityX){
        this.ballVelocityX=velocityX;
    }

    //metodi per gestire la logica della matrice
    public void damageBrick(int row, int col){
        level.brickMatrix[row][col]=5;
    }

    public void destroyedBrick(int row, int col){
        level.brickMatrix[row][col]=0;
    }

    //metodo per tenere conto del livello in cui siamo e in tal modo possiamo ripristinare la partita
    public void loadSaveLevel(int levelNumber){
        switch (levelNumber){
            case 1:
                level=new Level1();
                break;
            case 2:
                level=new Level2();
                break;
            case 3:
                level=new Level3();
                break;
        }
    }

    public void setUpSavedGame(SaveGame save) {
        getLogic().setPlayerName(save.PlayerName);
        getLogic().setColorShuttle(save.ColorShuttle);
        this.timeRemaining = save.TimeRemaining;
        this.lifeRemaining = save.LifeRemaining;
        this.maxLenghtShuttle = save.WidthShuttle;
        loadSaveLevel(save.levelNumber);
        level.setSaveBrickMatrix(save.BrickMatrix);
    }

    public boolean isLastLevel() {
        return level.getNextLevel() == null;
    }


    protected boolean checkIfNoBrick(int row, int col) {
        boolean answer;
        if (row >= level.brickMatrix.length || col >= level.brickMatrix[0].length)
            answer = true;
        else {
            answer = level.brickMatrix[row][col] == 0;
        }
        return answer;
    }

}//end class
