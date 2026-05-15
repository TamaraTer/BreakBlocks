package breakblocks.view;

import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

public class Brick extends Rectangle {
    //variabili che limita lo spazio di movimento della barra
    public static final double LEFT_LIMIT = 20;
    public static final double RIGHT_LIMIT = 579;
    //variabili che specifica la velocità di movimento della barra
    public static final int SHUTTLE_SPEED = 14;
    private boolean brickVisible; // Stato di visibilità del mattoncino
    private Color color;          // Colore del mattoncino
    protected int row;
    protected int col;

    // Costruttore
    public Brick(double x, double y, double width, double height, Color color, int row, int col) {
        super(width, height); // Imposta larghezza e altezza
        this.setX(x); // Imposta la posizione X
        this.setY(y); // Imposta la posizione Y
        this.color = color;
        this.setFill(color);
        this.setStroke(Color.BLACK);
        this.brickVisible = true;
        this.row = row;
        this.col = col;
    }

    //Ci restituisce se il mattoncino è visibile o meno
    public boolean isBrickVisible() {
        return brickVisible;
    }
    //imposta il mattoncino visibile o meno
    public void setBrickVisible(boolean brickVisible) {
        this.brickVisible = brickVisible;
        if (brickVisible) {
            this.setFill(this.color); // Usa il colore salvato
            this.setStroke(Color.BLACK); // Bordo nero
            this.applyShadow();
            this.applyLightEffect();
        } else {
            this.setFill(Color.TRANSPARENT);
            this.setStroke(Color.TRANSPARENT);
        }
    }

    public Color getColor() {
        return this.color; // Ritorna il colore originale salvato
    }

    public void setColor(Color color) {
        this.color = color; // Aggiorna il colore salvato
        if (brickVisible) {// Aggiorna il riempimento solo se visibile
            this.setFill(color);
        }
    }

    // Metodo per aggiungere un effetto ombra
    public void applyShadow() {
        DropShadow shadow = new DropShadow();
        shadow.setOffsetX(5); // Offset orizzontale
        shadow.setOffsetY(5); // Offset verticale
        shadow.setRadius(5);  // Raggio dell'ombra
        shadow.setColor(Color.web("#171717")); // Colore dell'ombra
        this.setEffect(shadow); // Applica l'effetto al rettangolo
    }

    // Metodo per applicare l'effetto di chiaro-scuro
    public void applyLightEffect() {
        // Gradiente lineare: dal colore chiaro al colore scuro
        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, this.color.brighter()),  // Colore più chiaro
                new Stop(1, this.color.darker())     // Colore più scuro
        );
        this.setFill(gradient);  // Imposta il gradiente come riempimento
    }

    public void smoothCorners(double arcWidth, double arcHeight) {
       this.setArcWidth(arcWidth);   // Imposta la larghezza dell'arco
       this.setArcHeight(arcHeight); // Imposta l'altezza dell'arco
    }

    public static void movementShuttle(Brick shuttle, Pane window) {
        // Assicuriamoci che il focus sia sul window per ricevere eventi della tastiera
        window.setFocusTraversable(true);
        window.requestFocus();

        // Aggiungi un event handler per la tastiera
        window.setOnKeyPressed((
                KeyEvent event) -> {
            switch (event.getCode()) {
                //prendiamo il massimo tra il limite sx e la posizione che mi calcola
                case A -> {
                    shuttle.setX(Math.max(LEFT_LIMIT, shuttle.getX() - SHUTTLE_SPEED));
                }
                //prendiamo il minimo tra il limite dx-lo shuttle e la posizione che mi calcola
                case D -> {
                    shuttle.setX(Math.min(RIGHT_LIMIT - shuttle.getWidth(), shuttle.getX() + SHUTTLE_SPEED));
                }
            }
        });
    }
}//end class





