import java.io.File;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

public class AppC extends Application {

    @Override
    public void start(Stage stage) {
        File videoFile = new File("src/mario.mp4");
        if (!videoFile.exists()) {
            videoFile = new File("bin/mario.mp4");
        }
        if (!videoFile.exists()) {
            throw new IllegalStateException("No se encuentra mario.mp4 en src o bin");
        }

        Media video = new Media(videoFile.toURI().toString());
        MediaPlayer reproductor = new MediaPlayer(video);
        MediaView vista = new MediaView(reproductor);

        vista.setFitWidth(640);
        vista.setFitHeight(480);
        vista.setPreserveRatio(true);

        StackPane root = new StackPane(vista);
        Scene escena = new Scene(root, 640, 480);

        stage.setTitle("Super Mario");
        stage.setScene(escena);
        stage.setResizable(true);
        stage.show();

        reproductor.play();
        stage.setOnCloseRequest(event -> reproductor.stop());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
