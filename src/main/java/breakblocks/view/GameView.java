package breakblocks.view;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

import static breakblocks.view.ConstantsView.*;
import static breakblocks.view.View.getLogic;
import static breakblocks.view.View.getView;

public class GameView implements GenericGUI {

    @FXML
    private AnchorPane window, victoryPane;
    @FXML
    private ImageView levelImage, cup;
    @FXML
    private Rectangle rectangleMenu, popUpRectangle;
    @FXML
    private Text timerText, lifeText,nicknameText;
    @FXML
    private Button saveandexitbutton, mainButton,nextLevelButton,mainButton1,mainButton2;
    @FXML
    private Label timerLabel, nicknameLabel, resultLabel,resultFinalLabel;
    @FXML
    private Label lifeLabel;

    private Timeline timeline;//Timeline per gestire la logica di gioco
    protected int REFRESH_TIMELINE=16;
    protected int REFRESH_TIME_TIMELINE=1;
    protected int REFRESH_LIFE_TIMELINE=2;
    private Timeline lifeTimeline;
    private Timeline timelineTimer;
    Ball ball;
    Brick shuttle;
    List<Brick> bricks = new ArrayList<>();


    //Definiamo il metodo che ci permette di ritornare alla schermata principale
    @FXML
    void goToMainMenu() {
        getLogic().writeSaveFile();
        getView().changeRoot(MAIN_MENU);
        getView().stopFinalChampionsSFX();
        timelineTimer.stop(); // Ferma il timer
        timeline.stop();      // Ferma il gioco
        if(lifeTimeline!=null) {
            lifeTimeline.stop();
        }
    }

    @FXML
    void nextLevel() {
        getLogic().nextLevel();
        timerLabel.setText(" " + getLogic().formatTime(getLogic().getTimeRemaining()));
        //settiamo a false i pouUpScreen
        PopUpScreen.setPopUpRectangle(popUpRectangle);
        PopUpScreen.setMainButton(mainButton);
        PopUpScreen.setNextLevelButton(nextLevelButton);
        PopUpScreen.setResultLabel(resultLabel);
        getView().playMusic();
    }

    //metodo per far realizzare un timer che decresce ogni secondo
    private void startTimer() {
        timelineTimer = new Timeline(new KeyFrame(Duration.seconds(REFRESH_TIME_TIMELINE), event -> {
            if (getLogic().getTimeRemaining() > 0) {
                getLogic().decrementTimeRemaining();
                timerLabel.setText(" " + getLogic().formatTime(getLogic().getTimeRemaining()));
            }
            if (getLogic().getTimeRemaining() <= 0 || getLogic().getLifeRemaining() <= 0) {
                timelineTimer.stop(); // Ferma il timer
                timeline.stop();      // Ferma il gioco
                lostLevel();          // Mostra il messaggio di sconfitta
            }
        }));
        timelineTimer.setCycleCount(Timeline.INDEFINITE); // Esegui all'infinito, finché non viene fermato
        timelineTimer.play();
    }

    public void decrementLife() {
        getLogic().modifyLifeRemaining(-1); // Decrementa le vite
        lifeLabel.setText(" " + getLogic().getLifeRemaining());// Aggiorna la Label
        // Controlla se il gioco è finito
        if (getLogic().getLifeRemaining() <= 0) {
            timeline.stop(); // Ferma il gioco
            lostLevel();
        } else {
            timeline.pause(); // Pausa per dare tempo all'utente
            lifeTimeline = new Timeline(new KeyFrame(Duration.seconds(REFRESH_LIFE_TIMELINE), e ->
                    timeline.play()));
            lifeTimeline.play(); // Riavvia dopo 2 secondI
        }
    }

    public void increaseLife(){
        lifeLabel.setText(" " + getLogic().getLifeRemaining());  // Aggiorna la Label
    }

    public void lostLevel() {
        getView().stopMusic();
        getView().playLostSFX();
        PopUpScreen.setVisiblePopUpRectangle(popUpRectangle);
        PopUpScreen.setVisibleMainButton(mainButton1);
        PopUpScreen.setLostResultLabel(resultLabel);
    }

    public void victoryLevel(){
        getView().stopMusic();
        getView().playWinSFX();
        PopUpScreen.setVisiblePopUpRectangle(popUpRectangle);
        PopUpScreen.setVisibleMainButton(mainButton);
        PopUpScreen.setVisibleNextLevelButton(nextLevelButton);
        PopUpScreen.setVictoryResultLabel(resultLabel);
    }

    public void victoryGame(){
        getView().stopMusic();
        getView().playFinalChampionsSFX();
        PopUpScreen.setVisiblePopUpVictoryPane(victoryPane);
        victoryPane.setViewOrder(-50);
        PopUpScreen.setFinalVictoryLabel(resultFinalLabel);
    }


    public void setLevelImage(String imagePath) {
        levelImage.setImage(new Image(imagePath));
    }

    void repositionBall() {
        ball.setCenterX(INITIAL_BALL_POSITION_X);
        ball.setCenterY(INITIAL_BALL_POSITION_Y);
        ball.setVelocityX(INITIAL_BALL_VELOCITY_X);
        ball.setVelocityY(INITIAL_BALL_VELOCITY_Y);
        //aggiorno anche la velocità nella logica
        getLogic().setVelocityX(INITIAL_BALL_VELOCITY_X);
        getLogic().setVelocityY(INITIAL_BALL_VELOCITY_Y);
    }

    void initializeBall() {
        //Creazione della Palla
        double radius = 6;
        Color ballColor = Color.WHITE;
        Color stroke = Color.BLACK;

        //Controllo sull'esistenza o meno della pallina in modo da capire il da farsi sul passaggio al livello successivo
        if (ball == null) {
            ball = new Ball(INITIAL_BALL_POSITION_X, INITIAL_BALL_POSITION_Y, radius, ballColor);
            ball.setFill(ballColor);
            ball.setStroke(stroke);
            ball.setViewOrder(-1);
            window.getChildren().add(ball);
        } else {
            repositionBall();
        }
    }

    void initializeShuttle() {
        //Creazione dello shuttle
        double x = 246;
        double y = 600;
        double shuttleWidth = getLogic().getShuttleWidth();
        double shuttleHeight = 15;
        int row = 0;
        int col = 0;
        String colorShuttle = getLogic().getColorShuttle();
        Color color = Color.web(colorShuttle); //PASSO LA STRINGA DEL COLORE IN ESADECIMALE SALVATO DALL'UTENTE
        if (shuttle == null) {
            shuttle = new Brick(x, y, shuttleWidth, shuttleHeight, color, row, col);
            shuttle.applyShadow();
            shuttle.applyLightEffect();
            shuttle.smoothCorners(12, 12);
            window.getChildren().add(shuttle);
        } else {
            shuttle.setWidth(shuttleWidth);
            shuttle.setX(246);
        }
        Brick.movementShuttle(shuttle, window);
    }


    void initializeObject(int[][] brickMatrix) {
        setLevelImage(getLogic().getLevelImage());
        initializeShuttle();
        initializeBall();
        startTimer();

        // Dimensioni del mattoncino e posizione iniziale
        double startX = 20;
        double startY = 53;
        double brickWidth = 43;
        double brickHeight = 20;
        double spacing = 0;

        if (bricks != null) {
            for (Brick brick : bricks) {
                window.getChildren().remove(brick);
            }
            bricks.clear();
        }
        for (int row = 0; row < brickMatrix.length; row++) {
            for (int col = 0; col < brickMatrix[row].length; col++) {
                double x = startX + col * (brickWidth + spacing);
                double y = startY + row * (brickHeight + spacing);
                Color color = switch (brickMatrix[row][col]) {
                    case 1 -> Color.DARKGOLDENROD;
                    case 2 -> Color.BLUE;
                    case 3 -> Color.DARKVIOLET;
                    case 4 -> Color.DARKSLATEGRAY;
                    case 5 -> Color.LIGHTGRAY;
                    case 6 -> Color.RED;
                    default -> Color.TRANSPARENT;
                };
                Brick brick = new Brick(x, y, brickWidth, brickHeight, color, row, col);
                brick.setBrickVisible(brickMatrix[row][col] != 0);
                bricks.add(brick);
                window.getChildren().add(brick);
                brick.applyLightEffect();
                brick.applyShadow();
            }
        }

        CollisionView collisionView = new CollisionView(ball, shuttle, bricks);

        timeline = new Timeline(new KeyFrame(Duration.millis(REFRESH_TIMELINE), event -> {

            // Aggiorna posizione della palla
            ball.setCenterX(ball.getCenterX() + ball.getVelocityX());
            ball.setCenterY(ball.getCenterY() + ball.getVelocityY());

            collisionView.collisionLeftSide();
            collisionView.collisionRightSide();
            collisionView.collisionBottom();
            collisionView.collisionTop();
            collisionView.collisionShuttle();
            collisionView.BrickCollision();

            boolean allBricksCleared = bricks.stream()
                    .allMatch(brick -> !brick.isBrickVisible() || Color.DARKGOLDENROD.equals(brick.getColor()));
            if (allBricksCleared) {
                timeline.stop(); // Ferma il gioco
                timelineTimer.stop();
                if (!getLogic().isLastLevel()) {
                    victoryLevel();
                } else {
                    victoryGame();
                }
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    } //chiude metodo initialize Objects


    @Override
    public void initialize() {
        //inizializziamo il nome inserito dall'utente
        String namePlayer = getLogic().getPlayerName().toUpperCase();
        nicknameLabel.setText(" " + namePlayer);
        //settiamo i pannelli popUp a false
        PopUpScreen.setPopUpRectangle(popUpRectangle);
        PopUpScreen.setMainButton(mainButton);
        PopUpScreen.setMainButton(mainButton1);
        PopUpScreen.setNextLevelButton(nextLevelButton);
        PopUpScreen.setResultLabel(resultLabel);
        PopUpScreen.setPopUpVictoryPane(victoryPane);

        initializeObject(getLogic().getBrickMatrix());
        lifeLabel.setText(" " + getLogic().getLifeRemaining());
    }//end initialize

}//end class