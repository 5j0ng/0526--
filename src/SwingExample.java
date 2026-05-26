import javax.swing.*;
public class SwingExample {
    public static void main(String[] args) {
        JFrame jf = new JFrame("Swing Example");
        jf.setSize(300, 200);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton button = new JButton("Click Me");
        jf.add(button);

        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
    }
}
