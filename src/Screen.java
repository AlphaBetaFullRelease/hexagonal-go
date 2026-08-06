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

        this.game = new Game(Game.Size.LARGE);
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

        // draw stones
        for (int i = 0; i < game.getSideLength() * 2 - 1; i++) {
            for (int j = 0; j < game.getSideLength() * 2 - 1; j++) {
                int stone = game.getStone(i, j);

                if (stone == 1) {
                    int[] point = convertGameCoordsToScreenCoords(i, j);
                    g.setColor(Color.BLACK);
                    g.fillArc(point[0] - 10, point[1] - 10, 20, 20, 0, 360);
                } else if (stone == 2) {
                    int[] point = convertGameCoordsToScreenCoords(i, j);
                    g.setColor(Color.WHITE);
                    g.fillArc(point[0] - 10, point[1] - 10, 20, 20, 0, 360);
                }
            }
        }
    }

    private int[] convertScreenCoordsToGameCoords(int x, int y) {
        int sideLength = game.getSideLength();
        double triLength = 250.0 / (sideLength - 1);
        int[] point = new int[2];

        point[1] = (int) ((y - (50 - triLength / 2)) / triLength);
        int base = (int) (175 - point[1] * triLength / 2);
        int i = 0;
        while (i < 50 /* arbitrarily large, should be out of bounds of the screen */) {
            // I hate this. I tried to make this purely algebraic. I'm sure it's possible, but I seriously struggled to get it perfect. So it's this instead.
            if (Math.abs(x - (base + i * triLength)) < triLength / 2) {
                break;
            }

            if (Math.abs(x - (base - i * triLength)) < triLength / 2) {
                i = -i;
                break;
            }

            i++;
        }
        point[0] = i;

        return point;
    }

    private int[] convertGameCoordsToScreenCoords(int x, int y) {
        int sideLength = game.getSideLength();
        double triLength = 250.0 / (sideLength - 1);
        int[] point = new int[2];

        point[0] = (int) (x * triLength + (50 - triLength / 2) + ((4 - y) * 2 / triLength) + triLength / 2 + (125 - 0.5 * triLength * y));
        point[1] = (int) (y * triLength + (50 - triLength / 2) + triLength / 2);

        //System.out.println(x + " " + y + " | " + point[0] + " " + point[1]);

        return point;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // place a stone
        // but first, we need to find out what intersection we're nearest to!
        int[] point = convertScreenCoordsToGameCoords(e.getX(), e.getY());
        game.placeStone(point[0], point[1]);
        //System.out.println(e.getX() + " " + e.getY() + " | " + point[0] + " " + point[1]);
        repaint();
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
