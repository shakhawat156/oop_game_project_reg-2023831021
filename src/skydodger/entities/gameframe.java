package skydodger.entities;
import javax.swing.JFrame;
public class gameframe extends JFrame {
    public gameframe() {
        setTitle("Sky Dodger");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new gamepanel());
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
