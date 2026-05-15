package breakblocks.logic;

public interface ILogic {

    void setSetting (String section, String setting, Object value);
    <T> T getSetting (String section, String setting, Class<T> whichClass);

    //Metodi che verranno richiamati dal modulo view per interagire con l modulo logic
    void setPlayerName(String nickname);
    void setColorShuttle(String colorShuttle);

    String getColorShuttle();
    String getPlayerName();

    void createGameLogic();

    int[][] getBrickMatrix();

    String getLevelImage();

    int getShuttleWidth();

    String formatTime(int seconds);

    void nextLevel();

    int getTimeRemaining();

    int getLifeRemaining();

    void decrementTimeRemaining();

    void modifyLifeRemaining(int modify);

    void setVelocityX(double velocityX);

    void setVelocityY(double velocityY);

    void logicCollisionLeftSide();
    void logicCollisionRightSide();
    void logicCollisionTopSide();
    void logicCollisionBottomSide();

    void logicCollisionRightShuttle();
    void logicCollisionTopShuttle(double hitPosition, double constantSpeed);
    void logicCollisionLeftShuttle();

    void logicCollisionBrickRight();
    void logicCollisionBrickLeft();
    void logicCollisionBrickTop();
    void logicCollisionBrickBottom();


    void damageBrick(int row, int col);

    void destroyedBrick(int row, int col);

    void setUpSavedGame();

    void writeSaveFile();

    void applySettingsChanges();

    boolean isLastLevel();

    boolean checkIfNoBrick(int row, int col);
}//end class

