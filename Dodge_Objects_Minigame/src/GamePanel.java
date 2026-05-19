import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements KeyListener{
    // Handles gameplay, drawing and user input
    
    // Private Attributes
    private MiniGame frame; // used to switch panels
    private int posX; // stick figure's x position
    private int posY; // stick figure's y position
    private char pos = 'c'; // stick figure state ('l' = left, 'r' = right, 'c' = centre)
    private ArrayList<FallingObject> objects; // list of falling objects
    private Timer timer; // game loop timer
    private int spawnCounter = 0; // controls timing of spawning objects
    private int score = 0; // user's score
    private boolean gameOver = false; // tracks if game is over
    private boolean win = false; // tracks if game is won
    private JButton mButton; // return to menu button after game ends

    /**
     * Constructs the game panel and initializes game variables, objects,
     * listeners, and the timer used for updating the game.
     */
    public GamePanel(MiniGame frame) {
        this.frame = frame;

        setLayout(null);
        mButton = new JButton("Return");
        mButton.setBounds(450, 300, 100, 30);
        mButton.setVisible(false);
        add(mButton);

        mButton.addActionListener(e -> { frame.returnToMenu(); }); // returns to menu after button is pressed

        // Initial stick figure position
        posX = 500-20;
        posY = 350;

        objects = new ArrayList<>();

        // Initial falling objects, random size and position within a given range
        int size = (int)(Math.random() * 51 + 50);
        int randPos = (int)(Math.random() * (1000 - size));
        objects.add(new FallingObject(randPos, 0, size, 5, 'b'));
        size = (int)(Math.random() * 51 + 50);
        randPos = (int)(Math.random() * (1000 - size));
        objects.add(new FallingObject(randPos, 0, size, 5, 'c'));
        size = (int)(Math.random() * 51 + 50);
        randPos = (int)(Math.random() * (1000 - size));
        objects.add(new FallingObject(randPos, 0, size, 5, 's'));
        size = (int)(Math.random() * 51 + 50);
        randPos = (int)(Math.random() * (1000 - size));
        objects.add(new FallingObject(randPos, 0, size, 5, 't'));

        setBackground(new Color(153, 255, 255)); // Adds a light cyan background
        setFocusable(true);
        addKeyListener(this);


        // Timer updates the state of the game: movement, object spawning, collision and score
        timer = new Timer(30, e -> {

            // Move objects
            for (FallingObject obj : objects) {
                obj.move();
            }

            // Remove offscreen objects
            for (int i = objects.size() - 1; i >= 0; i--) {
                if (objects.get(i).isOffScreen(getHeight())) {
                    objects.remove(i);
                }
            }

            // Spawn new objects
            spawnCounter++;
            if (spawnCounter >= 30) {
                int new_size = (int)(Math.random() * 51 + 50);
                int x = (int)(Math.random() * (getWidth() - new_size));
                char[] types = {'b', 'c', 's', 't'};
                char type = types[(int)(Math.random() * types.length)];

                objects.add(new FallingObject(x, 0, new_size, 5, type));

                spawnCounter = 0;
            }

            // Detect collision and whether game is lost
            Rectangle playerRect = getHitBox();
            for (int i = objects.size() - 1; i >= 0; i--) {
                if (playerRect.intersects(objects.get(i).getHitBox())) { 
                    gameOver = true; 
                    mButton.setVisible(true);
                    timer.stop();
                    repaint();
                    break;
                }
            }

            // Score and win condition
            if (!gameOver) {
                score++;
                if (score >= 1000) {
                    win = true;
                    mButton.setVisible(true);
                    timer.stop();
                    repaint();
                }
            }
            
            repaint(); // redraw panel
        });

        timer.start();
    }

    /**
     * Draws the stick figure, falling objects, score, and game result messages.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        StickFigure sf = new StickFigure();
        sf.figure(g, posX, posY, 20, pos);

        for (FallingObject obj : objects) {
            obj.draw(g);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40)); // a nice font
            g.drawString("GAME OVER!", 370, 200);
        }

        if (win) {
            g.setColor(new Color(0, 153, 0)); // a nice green color
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("YOU WIN!", 390, 200);
        }
    }

    /**
     * Handles left and right arrow key presses to move the player.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        int move = 10;

        if (code == KeyEvent.VK_LEFT) { 
            int x = posX - move; 
            if (x >= 25) {
                posX = x;
                pos = 'l';
                repaint(); // redraws so stick figure is holding left arm up
            }
        } else if (code == KeyEvent.VK_RIGHT) {
            int x = posX + move; 
            if (x <= getWidth()-45) {
                posX = x;
                pos = 'r';
                repaint(); // redraws so stick figure is holding right arm up
            }
        }
    }

    /**
     * Resets so stick figure is holding no arms up when key is released.
     */
    @Override
    public void keyReleased(KeyEvent e) { 
        pos = 'c'; 
        repaint(); // redraws so stick figure holding no arms up
    }

    /**
     * Unused because the game only needs key presses and releases.
     */
    @Override 
    public void keyTyped(KeyEvent e) {}

    /**
     * Returns a hitbox used for collision detection with falling objects.
     */
    public Rectangle getHitBox() {
        int r = 20;

        int hitboxWidth = r;
        int hitboxHeight = r * 2;
        int hitboxX = posX - hitboxWidth / 2;
        int hitboxY = posY + r/2;

        return new Rectangle(hitboxX, hitboxY, hitboxWidth, hitboxHeight);
    }
}
