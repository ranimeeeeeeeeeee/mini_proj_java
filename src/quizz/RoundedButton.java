package quizz;


import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {
    public RoundedButton(String label) {
        super(label);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 16));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Gradient Purple to Pink bech tji m3a el Card el jdida
        GradientPaint gradient = new GradientPaint(0, 0, new Color(142, 68, 173), getWidth(), 0, new Color(255, 133, 162));
        
        if (getModel().isPressed()) {
            g2.setColor(new Color(125, 60, 155));
        } else if (getModel().isRollover()) {
            g2.setPaint(gradient); // Tawwa twalli tbeddel lounha ki t’7ot el mouse fou9ha
        } else {
            g2.setColor(new Color(155, 89, 182)); // Loun Mauve kima t7eb
        }

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40); 
        super.paintComponent(g);
    }
}