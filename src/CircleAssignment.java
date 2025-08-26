import javax.swing.*;
import java.awt.*;

public class CircleAssignment extends JFrame {


    public static void main(String[] args) {

        //Skapar JFrame GUI så att man ser panelen samt att man skapar de olika
        //kvadraterna med. När man startar programmet så är default värdet av färgen röd.
        JFrame frame = new JFrame("Cirkel");
        CircleEditor panel = new CircleEditor();
        frame.add(panel, BorderLayout.CENTER);

        JPanel colorPanel = new JPanel();
        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};
        for (Color c : colors) {
            JButton button = new JButton();
            button.setBackground(c);
            button.setPreferredSize(new Dimension(30, 30));
            button.addActionListener(e -> panel.selectedColor = c);
            //button.addActionListener(panel.selectedColor = c);
            colorPanel.add(button);
        }

        //Här skapas framen och sätter width och height samt andra options såsom exit on close.
        frame.add(colorPanel, BorderLayout.NORTH);

        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}