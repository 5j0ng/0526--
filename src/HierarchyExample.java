import java.awt.*;
import javax.swing.*;

public class HierarchyExample extends JFrame {
    public HierarchyExample() {
        setTitle("Swing Example");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel1 = new JPanel();
        panel1.setBorder(BorderFactory.createTitledBorder("패널1"));

        JPanel panel2 = new JPanel();
        panel2.setBorder(BorderFactory.createTitledBorder("패널2"));

        JButton button1 = new JButton("버튼 1");
        JButton button2 = new JButton("버튼 2");

        panel1.add(button1);
        panel2.add(button2);

        setLayout(new BorderLayout());
        add(panel1, BorderLayout.WEST);
        add(panel2, BorderLayout.EAST);

        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HierarchyExample frame = new HierarchyExample();
            frame.setVisible(true);
        });
    }
}
