module breakblocks {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;
    requires ini4j;
    requires javafx.media;
    requires json.simple;

    opens breakblocks to javafx.graphics, javafx.fxml;
    opens breakblocks.view to javafx.graphics, javafx.fxml;
    opens breakblocks.logic to javafx.base;
}