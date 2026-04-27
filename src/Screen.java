import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Screen extends JPanel implements MouseListener {
    private final int WIDTH = 600;
    private final int HEIGHT = 600;
    private final Color BOARD_COLOR = new Color(227, 160, 56);

    private Game game;

    public Screen() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.addMouseListener(this);
        this.setFocusable(true);

        this.game = new Game(Game.Size.SMALL);
    }

    @Override
    public void paint(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;

        // draw background
        g.setColor(BOARD_COLOR);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // draw board intersections
        g.setColor(Color.BLACK);
        int sideLength = game.getSideLength();
        double triLength = 250.0 / (sideLength - 1); // length of horizontal base of triangles

        for (int i = 0; i < sideLength; i++) {
            // draw rows
            g.drawLine((int) (175 - triLength / 2 * i), (int) (50 + triLength * i), (int) (425 + triLength / 2 * i), (int) (50 + triLength * i));
            g.drawLine((int) (175 - triLength / 2 * i), (int) (550 - triLength * i), (int) (425 + triLength / 2 * i), (int) (550 - triLength * i));

            // draw down-left diagonals
            g.drawLine((int) (175 + triLength * i), 50, (int) (50 + triLength / 2 * i), (int) (300 + triLength * i));
            g.drawLine((int) (550 - triLength / 2 * i), (int) (300 - triLength * i), (int) (425 - triLength * i), 550);

            // draw down-right diagonals
            g.drawLine((int) (50 + triLength / 2 * i), (int) (300 - triLength * i), (int) (175 + triLength * i), 550);
            g.drawLine((int) (425 - triLength * i), 50, (int) (550 - triLength / 2 * i), (int) (300 + triLength * i));
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
