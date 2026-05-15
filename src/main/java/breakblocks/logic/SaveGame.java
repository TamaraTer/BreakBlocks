package breakblocks.logic;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static breakblocks.logic.Logic.getLogic;

public class SaveGame {

    protected static void writeSaveFile() {
        try {
            JSONObject saveContent = new JSONObject();
            saveContent.put("PlayerName", PlayerChoose.getPlayerName());
            saveContent.put("ColorShuttle", PlayerChoose.getColorShuttle());
            saveContent.put("WidthShuttle", getLogic().gameLogic.level.maxWidthShuttle);
            saveContent.put("BrickMatrix", generateMatrixString(getLogic().gameLogic.level.getBrickMatrix()));
            saveContent.put("TimeRemaining", getLogic().gameLogic.getTimeRemaining());
            saveContent.put("LifeRemaining", getLogic().gameLogic.getLifeRemaining());
            String classIndex=getLogic().gameLogic.level.getClass().toString();
            saveContent.put("levelNumber", classIndex.charAt(classIndex.length()-1));//prendo ultimo carattere della stringa

            String savePath = "./save.json";
            Files.writeString(Path.of(savePath), saveContent.toString());
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    private static String generateMatrixString(int[][] brickMatrix) {
        String out = "";
        for (int i = 0; i<14 ; i++) {
            for (int j = 0; j<13 ; j++) {
                out = out.concat(String.valueOf(brickMatrix[i][j]));
            }
            out = out.concat("\n");
        }
        return out;
    }

    String PlayerName;
    String ColorShuttle;
    int WidthShuttle;
    int TimeRemaining;
    int LifeRemaining;
    int[][] BrickMatrix;
    int levelNumber;

    private SaveGame() {
        try (FileReader reader = new FileReader("./save.json")) {
            JSONParser parser = new JSONParser();
            Object objSave = parser.parse(reader);
            JSONObject save = (JSONObject) objSave;

            String generateMatrixString = (String) save.get("BrickMatrix");

            PlayerName=(String) save.get("PlayerName");
            ColorShuttle=(String) save.get("ColorShuttle");
            WidthShuttle=((Long)save.get("WidthShuttle")).intValue();
            TimeRemaining=((Long) save.get("TimeRemaining")).intValue();
            LifeRemaining=((Long) save.get("LifeRemaining")).intValue();
            levelNumber=((Long) save.get("levelNumber")).intValue();

            BrickMatrix = parseSquareMatrixString(generateMatrixString);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static SaveGame readSaveGame () {
        return new SaveGame();
    }

    private int[][] parseSquareMatrixString (String matrixString) {
        String[] stringArray = matrixString.split("\n");
        int[][] intMatrix = new int[14][13];
        for (int row = 0; row <14; row++){
            for (int col = 0; col<13; col++) {
                intMatrix[row][col] = Character.getNumericValue(stringArray[row].charAt(col));
            }
        }
        return intMatrix;
    }

}//end class

