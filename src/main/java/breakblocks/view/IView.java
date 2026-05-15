package breakblocks.view;

public interface IView {
    void setCurrentScene(GenericGUI scene);

    void initializeObject(int[][] brickMatrix);

    void increaseLife();

    void repositionBall();

    void decrementLife();

    void setVelocityX(double velocityX);

    void setVelocityY(double velocityY);

}//end class
