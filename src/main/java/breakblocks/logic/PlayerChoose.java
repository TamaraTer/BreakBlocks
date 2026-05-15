package breakblocks.logic;

//CLASSE CHE DEFINISCE LE INTERAZIONI DELL'UTENTE CON IL GIOCO

public class PlayerChoose {
    private static String playerName;
    private static String colorShuttle;
    private static final String NERO="#000000";
    private static final String BIANCO="#FFFFFF";
    private static final String BORDOUX="#800020";
    private static final String VIOLA="#9400d3";
    private static final String GRIGIO="#808080";

    //Metodo per impostare il nome utente
    public static void setPlayerName(String name) {
        PlayerChoose.playerName = name;
    }

    public static String getPlayerName() {
        return PlayerChoose.playerName;
    }

    //Metodo per impostare il colore dello shuttle
    public static void setColorShuttle(String name) {
        PlayerChoose.colorShuttle = name;
    }

    public static String getColorShuttle() {
        return switch (PlayerChoose.colorShuttle.toLowerCase()) {
            case "nero" -> NERO;
            case NERO-> NERO;
            case "bianco" -> BIANCO;
            case BIANCO -> BIANCO;
            case "bordoux" ->BORDOUX;
            case BORDOUX ->BORDOUX;
            case "viola" -> VIOLA;
            case VIOLA-> VIOLA;
            default -> BIANCO;
        };
    }

}//end class

