import java.io.File;
import java.lang.Exception;
import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class App {
    public static void main(String[] args) throws Exception {

        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Super Mario");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(800, 600);
            ventana.setLayout(new BorderLayout());
            JPanel padIzda = new JPanel();
            JFXPanel fxPanel = new JFXPanel();

            ventana.add(padIzda, BorderLayout.EAST);
            ventana.add(fxPanel, BorderLayout.CENTER);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);

            Platform.runLater(() -> {
                String rutaArchivo = new File("src\\mario.mp4").toURI().toString();
                Media video = new Media(rutaArchivo);
                MediaPlayer reproductor = new MediaPlayer(video);
                MediaView vista = new MediaView(reproductor);

                vista.setFitWidth(640);
                vista.setFitHeight(480);
                vista.setPreserveRatio(true);

                StackPane root = new StackPane(vista);
                Scene escena = new Scene(root, 640, 480);

                fxPanel.setScene(escena);
                reproductor.play();

            });
        });
    }
}
