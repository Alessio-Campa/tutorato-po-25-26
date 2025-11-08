package tests;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MovingCircle extends JPanel implements KeyListener {

    // Circle position
    private int x = 60;
    private int y = 60;

    // Circle size
    private final int RADIUS = 30;

    public MovingCircle() {
        setBackground(Color.WHITE);
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillOval(x, y, RADIUS, RADIUS);
    }

    // Move the circle based on key pressed
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        int step = 30; // movement step size

        switch (key) {
            case KeyEvent.VK_W: // up
                y -= step;
                break;
            case KeyEvent.VK_S: // down
                y += step;
                break;
            case KeyEvent.VK_A: // left
                x -= step;
                break;
            case KeyEvent.VK_D: // right
                x += step;
                break;
        }

        // repaint to update the circle's new position
        super.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moving Circle with WASD");
        MovingCircle panel = new MovingCircle();

        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
