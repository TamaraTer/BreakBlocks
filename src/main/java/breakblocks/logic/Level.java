package breakblocks.logic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Objects;

public abstract class Level {
    protected int maxTime;
    protected int maxLife;
    protected int maxWidthShuttle;

    public Level(int maxTime,int maxLife,int maxWidthShuttle){
        this.maxTime=maxTime;
        this.maxLife=maxLife;
        this.maxWidthShuttle = maxWidthShuttle;
    }

    public Level(){}

    //vogliamo un metodo che legge il csv e salva tutto in una matrice
    public int[][] brickMatrix;
    String csvPath;

    public void setBrickMatrix() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream(csvPath))))) {
            String line;
            int row = 0;
            brickMatrix = new int[14][13];
            //fino a che c'è una riga creo un array diviso dalla virgola
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                for (int col = 0; col < values.length; col++) {
                    brickMatrix[row][col] = Integer.parseInt(values[col]);
                };
                row++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }//chiude set

    public void setSaveBrickMatrix(int [][] matrix) {
       brickMatrix=new int[14][];
        for (int i=0;i< matrix.length;i++){
            brickMatrix[i]=matrix[i].clone();
        }
    }
    public int[][] getBrickMatrix(){
        return brickMatrix;
    }//chiude get

    public abstract Level getNextLevel();
    public abstract String getLevelImage();

}//end class
