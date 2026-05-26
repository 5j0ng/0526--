import javax.swing.*;
import java.awt.*;
public class ContentPaneEx extends JFrame {
    public ContentPaneEx() {
        setTitle("Content Pane Example");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container contentPane = getContentPane();
        contentPane.setLayout(new FlowLayout());
        contentPane.setBackground(Color.ORANGE);

        contentPane.add(new JButton("ok") );
        contentPane.add(new JButton("cancel") ); 
        contentPane.add(new JButton("ignore") );
        
        setSize(300,150);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ContentPaneEx().setVisible(true);
    }
}
