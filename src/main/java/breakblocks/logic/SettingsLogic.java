package breakblocks.logic;

import org.ini4j.Ini;
import java.io.IOException;
import java.nio.file.*;
import static breakblocks.logic.Logic.*;

//E' LA CLASSE RELATIVA ALLE IMPOSTAZIONI DEL PROGRAMMA

public class SettingsLogic {
    //impostazioni correnti derivanti dal file .ini
    private Ini current;
    // percorso del file .ini
    private Path currentPath;

    /*Definisce il costruttore che determina il percorso delle impostazioni a
    partire dalla directory principali e va a caricare il file.ini*/
    public SettingsLogic() {
        try {
            String settingsDir = getLogic().getAppDirectory();
            currentPath = Path.of (settingsDir.concat("/current.ini"));
            if (!Files.exists(currentPath)) {
                Files.createFile(currentPath);
                getDefaultSettings();
            }
            current = new Ini (currentPath.toFile());
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    //imposta le impostazioni di default
    protected void getDefaultSettings() {
        try {
            Ini defaults = new Ini(this.getClass().getResource("Defaults.ini"));
            defaults.store(currentPath.toFile());
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    protected void setSetting (String section, String setting, Object value) {
        current.put(section, setting, value);
    }

    protected <T> T getSetting (String section, String setting, Class<T> whichClass) {
        return current.get(section, setting, whichClass);
    }

    protected void applySettingsChanges() {
        try {
            current.store();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

}//end class