import java.io.File;
import java.lang.Exception;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.plaf.BorderUIResource;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

public class AppTest extends Application {
    @Override 
    public void start(Stage primaryStage){
        Label label = new Label("Hola Javafx");
        /* StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 640, 480);
        primaryStage.setTitle("App de JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show(); */
        String rutaArchivo = new File("src\\mario.mp4").toURI().toString();

        Media video = new Media(rutaArchivo);
        MediaPlayer reproductor = new MediaPlayer(video);
        MediaView vista = new MediaView(reproductor);

        vista.setFitWidth(640);
        vista.setFitHeight(480);
        vista.setPreserveRatio(true);

        StackPane root = new StackPane(vista);
        Scene escena = new Scene(root, 640, 480);

        primaryStage.setTitle("Super Mario");
        primaryStage.setScene(escena);
        primaryStage.show();
        reproductor.play();
    }

    public static void main(String[] args) throws Exception {
        launch(args);
    }


}
