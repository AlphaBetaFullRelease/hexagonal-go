import javax.swing.*;

public class Window extends JFrame {
    public Window() {
        this.add(new Screen());
        this.pack();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("Hexagonal Go");
        this.setVisible(true);
    }
}
