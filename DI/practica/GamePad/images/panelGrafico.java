package images;

import javax.swing.GroupLayout;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.sun.javafx.geom.Dimension;

public class panelGrafico extends JPanel {
    public panelGrafico() {
        this.size(400, 800);
        this.setLayout(new GridBagLayout());
        GridBagConstraints datosGrid = new GridBagConstraints();
        JLabel texto = new JLabel("START GAME");
        datosGrid.gridx = 0;
        datosGrid.gridy = 0;
        datosGrid.weightx = 1.0;
        datosGrid.weighty = 1.0;
        datosGrid.fill = GridBagConstraints.BOTH;
        this.add(texto);
    }

    public void paintComponent(Graphics g) {
        Dimension dimensiones = getSize();
        ImageIcon imagenFondo = new ImageIcon("images\\superMarioStartPage.jpeg");
        g.drawImage(imagenFondo.getImage(), 0, 0, dimensiones.width, dimensiones.height, null);
        setOpaque(false);
        super.paintComponent(g);
    }
}
