package imgages;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

import com.sun.javafx.geom.Dimension;

public class panelGrafico extends JPanel {
    public  panelGrafico(){
        this.size(400,800);
        this.setLayout(new GroupLayout());
    }

    public void paintComponent(Graphics g){
        Dimension dimensiones = getSize();
        ImageIcon imagenFondo = new ImageIcon("images\\superMarioStartPage.jpeg");
        g.drawImage(imagenFondo, 0, 0, dimensiones.width, dimensiones.height, null);
        setOpaque(false);
        super.paintComponent(g);
    }
}
