import javax.swing.*;
import java.awt.*;
public class BoxLayoutExample {
    public static void main(String[] args) {
        JFrame jf = new JFrame("BoxLayout 예제");
        jf.setSize(300, 200);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new BoxLayout(jf.getContentPane(), BoxLayout.Y_AXIS)); // Y_AXIS: 수직 정렬

        jf.add(new JButton("버튼 1"));
        jf.add(new JButton("버튼 2"));
   jf.add(new JButton("버튼 3"));     

        jf.setVisible(true);
    }
}
