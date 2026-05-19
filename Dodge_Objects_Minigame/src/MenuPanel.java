import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {

    // Private Attributes
    private MiniGame frame; // used to switch panels
    
    /**
     * Constructs the menu panel and initializes buttons and labels.
     * Allows the user to start the game or view instructions.
     */
    public MenuPanel(MiniGame frame) {
        this.frame = frame;

        setLayout(null); // Using absolute positioning
    
        // Start Button
        JButton jb1 = new JButton("Start");
        jb1.setBounds(400, 100, 200, 30);
        add(jb1);

        jb1.addActionListener(e -> { frame.startGame(); }); // Switch to game panel
        

        // Instructions Button
        JButton jb2 = new JButton("Instructions");
        jb2.setBounds(400, 200, 200, 30);
        add(jb2);

        // Labels to display instructions
        JLabel line1 = new JLabel();
        line1.setBounds(650, 100, 300, 200);
        add(line1);
        JLabel line2 = new JLabel();
        line2.setBounds(650, 120, 300, 200);
        add(line2);
        JLabel line3 = new JLabel();
        line3.setBounds(650, 140, 300, 200);
        add(line3);
        JLabel line4 = new JLabel();
        line4.setBounds(650, 160, 300, 200);
        add(line4);
        JLabel line5 = new JLabel();
        line5.setBounds(650, 180, 300, 200);
        add(line5);

        jb2.addActionListener(e -> {
            // Instructions displayed after button is clicked:
            line1.setText("The goal of the game is to dodge incoming objects,");
            line2.setText("but beware...one hit and it's over.");
            line3.setText("Use your right and left arrow keys to dodge.");
            line4.setText("Maximizing the window makes the game easier.");
            line5.setText("Reach a score of 1000 to win!");
        });
    }

    /**
     * Draws a stick figure on the menu screen.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        StickFigure sf = new StickFigure();
        sf.figure(g, 200, 150, 50, 'c');
    }

}
