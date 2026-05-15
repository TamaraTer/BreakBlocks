package breakblocks.view;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

import static breakblocks.view.ConstantsView.INITIAL_BALL_VELOCITY_X;
import static breakblocks.view.ConstantsView.INITIAL_BALL_VELOCITY_Y;

public class Ball extends Circle {
    private double velocityX;
    private double velocityY;

    public Ball(double centerX, double centerY, double radius, Paint fill) {
        super(centerX, centerY, radius);
        this.setFill(fill);

        // Inizializza velocità
        this.velocityX = INITIAL_BALL_VELOCITY_X; // Velocità iniziale lungo X
        this.velocityY = INITIAL_BALL_VELOCITY_Y; // Velocità iniziale lungo Y
    }

    public double getVelocityX() {
        return velocityX;
    }

    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }

    public double getVelocityY() {
        return velocityY;
    }

    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
}//end class
