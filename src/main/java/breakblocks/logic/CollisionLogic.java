package breakblocks.logic;

import static breakblocks.logic.Logic.getLogic;
import static breakblocks.logic.Logic.getView;

//CLASSE CHE SI OCCUPA DI GESTIRE CIO' CHE ACCADE IN SEGUITO ALLE COLLISIONI

public class CollisionLogic{

    // Metodo che dice il da farsi se avviene la collisione con il lato SX
    public static void logicCollisionLeftSide(){
        double velocityX=getLogic().gameLogic.ballVelocityX;
        if(velocityX<0) { //se va verso sx significa che la velX<0, invertiamo il senso di marcia
            getLogic().gameLogic.setVelocityX(-velocityX);// Inverte la direzione orizzontale a livello logico
            getView().setVelocityX(-velocityX); // Inverte la direzione orizzontale a livello grafico
        }
    }

    // Metodo che dice il da farsi se avviene la collisione con il lato DX
    public static void logicCollisionRightSide(){
        double velocityX=getLogic().gameLogic.ballVelocityX;
        if(velocityX>0) {
            getLogic().gameLogic.setVelocityX(-velocityX);// Inverte la direzione orizzontale a livello logico
            getView().setVelocityX(-velocityX); // Inverte la direzione orizzontale a livello grafico
        }
    }

    // Metodo che dice il da farsi se avviene la collisione con il lato SUPERIORE
    public static void logicCollisionTopSide() {
        double velocityY=getLogic().gameLogic.ballVelocityY;
        if(velocityY<0) { //se va in su significa che la velY<0, invertiamo il senso di marcia
            getLogic().gameLogic.setVelocityY(-velocityY);// Inverte la direzione orizzontale a livello logico
            getView().setVelocityY(-velocityY); // Inverte la direzione orizzontale a livello grafico
        }
    }
    // Metodo che dice il da farsi se avviene la collisione con il lato INFERIORE
    public static void logicCollisionBottomSide() {
        getView().decrementLife();
        getView().repositionBall(); // Riposiziona la palla in seguito alla vita persa
    }

    // Metodo che dice il da farsi se avviene la collisione con il lato SUPERIORE DELLO SHUTTLE
    public static void logicCollisionTopShuttle(double hitPosition, double constantSpeed) {
        getLogic().gameLogic.setVelocityX(hitPosition * constantSpeed);
        getView().setVelocityX(hitPosition * constantSpeed);
        double velocityX = getLogic().gameLogic.ballVelocityX;
        getLogic().gameLogic.setVelocityY(-Math.sqrt(constantSpeed * constantSpeed - velocityX * velocityX));
        getView().setVelocityY(-Math.sqrt(constantSpeed * constantSpeed - velocityX * velocityX));
    }

    // Metodo che dice il da farsi se avviene la collisione con il lato SX DELLO SHUTTLE
    public static void logicCollisionLeftShuttle() {
        double velocityX = getLogic().gameLogic.ballVelocityX;
        getLogic().gameLogic.setVelocityX(-Math.abs(velocityX));// Inverte la direzione VERSO SX a livello logico
        getView().setVelocityX(-Math.abs(velocityX)); // Inverte la direzione VERSO SX a livello grafico
    }

    // Metodo che dice il da farsi se avviene la collisione con il lato DX DELLO SHUTTLE
    public static void logicCollisionRightShuttle() {
        double velocityX = getLogic().gameLogic.ballVelocityX;
        getLogic().gameLogic.setVelocityX(Math.abs(velocityX));// Inverte la direzione VERSO DX a livello logico
        getView().setVelocityX(Math.abs(velocityX)); // Inverte la direzione VERSO DX a livello grafico
    }

    public static void logicCollisionBrickLeft(){
        double velocityX = getLogic().gameLogic.ballVelocityX;
        Logic.getLogic().gameLogic.setVelocityX(-Math.abs(velocityX));// // Direzione orizzontale verso sinistra a livello logico
        getView().setVelocityX(-Math.abs(velocityX)); // Direzione orizzontale verso sinistra a livello grafico
    }

    public static void logicCollisionBrickRight(){
        double velocityX = getLogic().gameLogic.ballVelocityX;
        Logic.getLogic().gameLogic.setVelocityX(Math.abs(velocityX));// // Direzione orizzontale verso destra a livello logico
        getView().setVelocityX(Math.abs(velocityX)); // Direzione orizzontale verso destra a livello grafico
    }

    public static void logicCollisionBrickTop(){
        double velocityY = getLogic().gameLogic.ballVelocityY;
        getLogic().gameLogic.setVelocityY(-Math.abs(velocityY));// Inverte la direzione a livello logico
        getView().setVelocityY(-Math.abs(velocityY)); // Inverte la direzione a livello grafico
    }

    public static void logicCollisionBrickBottom(){
        double velocityY = getLogic().gameLogic.ballVelocityY;
        getLogic().gameLogic.setVelocityY(Math.abs(velocityY));// Inverte la direzione a livello logico
        getView().setVelocityY(Math.abs(velocityY)); // Inverte la direzione a livello grafico
    }

}//end class
