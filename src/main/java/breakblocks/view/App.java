package breakblocks.view;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.scene.Scene;

import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import java.util.Objects;

import static breakblocks.view.ConstantsView.MAIN_MENU;
import static breakblocks.view.View.*;

public class App extends Application {

    private final static int RESOLUTION_WIDTH = 600;
    private final static int RESOLUTION_HEIGHT = 650;

    //Stage rappresenta la finestra dell'applicazione (contenitore esterno)
    private static Stage stage;

    // Scene è il contenuto visibile all'interno dello stage, ciò che deve essere mostrato
    private static Scene scene;

    public static Stage getStage(){
        return stage;
    }

    /*Metodo per avviare l'interfaccia grafica dell'applicazione, andando ad impostare l'icona,
    le dimensioni e cio che deve essere mostrato*/
    @Override
    public void start(Stage stage) throws IOException{
       Image icon = new Image(Objects.requireNonNull(getClass().getResource("icon.png")).toString());

       getView().initializeMusic();//inizializziamo la musica e SFX

       App.stage=stage;//salva il riferimento dello stage in una variabile della classe app
       stage.getIcons().add(icon);
       stage.setMinHeight(RESOLUTION_HEIGHT);
       stage.setMinWidth(RESOLUTION_WIDTH);
       //Definiamo ora il layout dell'interfaccia principale prendendola dal file fxml
       scene = new Scene(loadFXML(MAIN_MENU));
       stage.setTitle("BreakBlocks");
       stage.setScene(scene);//mette la scena creata nello stage
       stage.show();//mostra la finestra all'utente
   }

    public static void changeRoot (String newRoot) {
        try {
            scene.setRoot(loadFXML(newRoot));
            stage.show();
        } catch (IOException ioe) {//eccezione se c'è errore nel caricamento del file fxml
            ioe.printStackTrace();
        }
    }

    //Metodo per caricare effettivamente il file fxml
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        Parent out = fxmlLoader.load();
        getView().setCurrentScene(fxmlLoader.getController());
        return out;
    }

    public static void main(String[] args) {
        launch(args);
    }
}//end class
