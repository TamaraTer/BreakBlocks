package breakblocks.view;

import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

import static breakblocks.view.ConstantsView.*;
import static breakblocks.view.View.getView;
import static breakblocks.view.View.getLogic;

import java.util.ArrayList;
import java.util.List;

//CLASSE CHE RICONOSCE SE E' AVVENUTA UNA COLLISIONE

public class CollisionView{

    private Ball ball;
    private Brick shuttle;
    private List<Brick> bricks;

    public CollisionView(Ball ball, Brick shuttle, List<Brick> bricks) {
        this.ball = ball;
        this.shuttle = shuttle;
        this.bricks = bricks;
    }

    public void collisionLeftSide() {
        if(ball.getCenterX() - ball.getRadius() <= LEFT_WINDOW_MARGIN)
            getLogic().logicCollisionLeftSide();
    }

    public void collisionRightSide() {
        if(ball.getCenterX() + ball.getRadius() >= RIGHT_WINDOW_MARGIN)
            getLogic().logicCollisionRightSide();
    }

    public void collisionTop() {
        if(ball.getCenterY() - ball.getRadius() <= TOP_WINDOW_MARGIN)
            getLogic().logicCollisionTopSide();
    }

    public void collisionBottom(){
        if(ball.getCenterY() + ball.getRadius() >= BOTTOM_WINDOW_MARGIN)
            getLogic().logicCollisionBottomSide();
    }

    public void collisionShuttle() {
        if (ball.getBoundsInParent().intersects(shuttle.getBoundsInParent())){
            double constantSpeed = Math.sqrt(ball.getVelocityX() * ball.getVelocityX() + ball.getVelocityY() * ball.getVelocityY());
            double shuttleLeft = shuttle.getX(); // Posizione del bordo sinistro dello shuttle
            double shuttleRight = shuttle.getX() + shuttle.getWidth(); // Posizione del bordo destro dello shuttle
            double shuttleTop = shuttle.getY(); // Posizione della parte superiore dello shuttle
            double shuttleBottom = shuttle.getY() + shuttle.getHeight(); // Posizione della parte inferiore dello shuttle

            // Caso 1: Collisione con la parte superiore della barra
            if (ball.getCenterX() >= shuttleLeft && ball.getCenterX() <= shuttleRight) {
                double hitPosition = (ball.getCenterX() - (shuttleLeft + shuttle.getWidth() / 2)) / (shuttle.getWidth() / 2);
                ball.setCenterY(shuttleTop - ball.getRadius()); // Allinea sopra la barra
                getLogic().logicCollisionTopShuttle(hitPosition,constantSpeed);
            }
            // Caso 2: Collisione con il lato sinistro della barra
            else if (ball.getCenterX() < shuttleLeft && ball.getCenterY() >= shuttleTop && ball.getCenterY() <= shuttleBottom) {
                ball.setCenterX(shuttleLeft - ball.getRadius()); // Allinea a sinistra dello shuttle
                getLogic().logicCollisionLeftShuttle();
            }
            // Caso 3: Collisione con il lato destro della barra
            else if (ball.getCenterX() > shuttleRight && ball.getCenterY() >= shuttleTop && ball.getCenterY() <= shuttleBottom) {
                ball.setCenterX(shuttleRight + ball.getRadius()); // Allinea a destra dello shuttle
                getLogic().logicCollisionRightShuttle();
            }
        }
    }


    public Brick collisionBrick(Ball ball, List<Brick> bricks) {
        List<Brick> collisions = new ArrayList<>();
        for (Brick brick : bricks) {
            if (brick.isBrickVisible() && ball.intersects(brick.getLayoutBounds())) {
                collisions.add(brick);
            }
        }
        Brick chosenBrick = null;
        double tempArea = 0;
        double area = 0;
        for (Brick brick : collisions) {
            Shape intersection = Shape.intersect(ball, brick);
            tempArea = intersection.getBoundsInLocal().getWidth() * intersection.getBoundsInLocal().getHeight();
            if (tempArea > area) {
                area = tempArea;
                chosenBrick = brick;
            }
        }
        return chosenBrick;
    }


    // metodo che gestisce la logica in seguito alla collisione con un mattoncino
    public void BrickCollision(){
        Brick collidedBrick = collisionBrick(ball, bricks);//otteniamo il mattoncino che viene colpito
        // Se il mattone è stato colpito, viene restituito (diverso da null->c'è intersezione) e se è visibile
        if (collidedBrick != null) {
            double brickLeft = collidedBrick.getX();//Coordinate del mattoncino colpito
            double brickRight = brickLeft + collidedBrick.getWidth();//Coordinate del mattoncino colpito
            double brickTop = collidedBrick.getY();//Coordinate del mattoncino colpito
            double brickBottom = brickTop + collidedBrick.getHeight();//Coordinate del mattoncino colpito
            double ballCenterX = ball.getCenterX();//Coordinate dela pallina
            double ballCenterY = ball.getCenterY();//Coordinate dela pallina
            boolean collisionHappend=false;

            // Verifica se la collisione è avvenuta con il lato verticale
            if (ballCenterY > brickTop && ballCenterY < brickBottom) {
                // Caso 1: Collisione con il lato sinistro del mattoncino
                if (ballCenterX <= brickLeft) {
                    getLogic().logicCollisionBrickLeft();//Avvisa il logic
                    collisionHappend=true;
                }
                // Caso 2: Collisione con il lato destro del mattoncino
                else if (ballCenterX >= brickRight) {
                    getLogic().logicCollisionBrickRight();//Avvisa il logic
                    collisionHappend=true;
                }
            }

            // Collisione con la parte superiore del mattoncino
                else if(ballCenterY <= brickTop && getLogic().checkIfNoBrick(collidedBrick.row-1,collidedBrick.col)){
                    getLogic().logicCollisionBrickTop();//Avvisa il logic
                    collisionHappend=true;
            // Collisione con la parte inferiore del mattoncino
                }else if(getLogic().checkIfNoBrick(collidedBrick.row+1,collidedBrick.col)){
                    getLogic().logicCollisionBrickBottom();//Avvisa il logic
                    collisionHappend=true;
            }


            if (collisionHappend) {
                if (collidedBrick.getColor() == Color.DARKGOLDENROD) {
                    collidedBrick.setBrickVisible(true); // Lascia visibile
                } else if (collidedBrick.getColor() == Color.DARKSLATEGRAY) {
                    collidedBrick.setBrickVisible(true); // Lascia visibile
                    collidedBrick.setColor(Color.LIGHTGRAY); // Cambia colore
                    getLogic().damageBrick(collidedBrick.row, collidedBrick.col);//aggiorno la matrice dal punto di vista logico
                } else if (collidedBrick.getColor() == Color.RED) {
                    collidedBrick.setBrickVisible(false); // Nasconde il mattoncino nella scena
                    getLogic().modifyLifeRemaining(+1);// aumento vite
                    getView().increaseLife();
                    getView().playIncreaseLifeSFX();
                    getLogic().destroyedBrick(collidedBrick.row, collidedBrick.col);//aggiorno la matrice dal punto di vista logico
                    bricks.remove(collidedBrick); // Rimuove il mattoncino dalla lista
                } else { // Vale per il blu, il rosa e per il grigio chiaro
                    collidedBrick.setBrickVisible(false); // Nasconde il mattoncino nella scena
                    getLogic().destroyedBrick(collidedBrick.row, collidedBrick.col);//aggiorno la matrice dal punto di vista logico
                    bricks.remove(collidedBrick); // Rimuove il mattoncino dalla lista
                }
            }
        }
    }//Chiude metodo

}//end class