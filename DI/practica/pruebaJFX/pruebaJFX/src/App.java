import java.io.File;
import java.awt.BorderLayout;
import java.awt.Button;
import java.lang.Exception;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.plaf.BorderUIResource;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;


public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame();
            ventana.setSize(800,600);
            ventana.setLayout(new BorderLayout());
            JPanel padIzda = new JPanel();
            JFXPanel fxPanel = new JFXPanel();

            ventana.add(padIzda, BorderLayout.EAST);
            ventana.add(fxPanel, BorderLayout.CENTER);
            ventana.setVisible(true);

        });

        Platform.runLater(() -> {
            Button fxButton = new Button("Botón de JavaFX");
            StackPane root = new StackPane(fxButton);
            fxPanel.setScene(new Scene(root));
        });

    }

}
