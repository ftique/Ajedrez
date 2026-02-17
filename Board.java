package proyectoFinal;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Board extends JPanel {
    public int tileSize = 60;
    
    int cols = 8;
    int rows = 8;
    
    public Board(){
        this.setPreferredSize(new Dimension(cols*tileSize,rows*tileSize));
    }
    
    public void paintComponent(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        
        for (int r=0; r<rows; r++){
            for(int c=0; c<cols; c++){
                g2d.setColor((c + r) % 2 == 0 ? new Color(227,198,181) : new Color(157,105,53));
                g2d.fillRect(c*tileSize, r*tileSize, tileSize, tileSize);
            }
        }
        
    }
}