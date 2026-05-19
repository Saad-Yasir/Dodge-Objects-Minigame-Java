import javax.swing.*;

public class MiniGame extends JFrame {
    // Main application window that switches between menu and game panels
    
    // Private Attributes
    private MenuPanel menu;
    private GamePanel game;

    /**
     * Constructs the main game window and initializes it with the menu panel,
     * sets up frame properties and displays initial screen.
     */
    public MiniGame() {
        super("Dodging Game");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menu = new MenuPanel(this);
        add(menu);

        setVisible(true);

    }

    /**
     * Starts the game by replacing the menu panel with the game panel.
     * Triggered after the user presses the "Start" button.
     */
    public void startGame() {
        remove(menu);
        game = new GamePanel(this);
        add(game);

        revalidate();
        repaint();

        game.requestFocusInWindow(); // ensures key inputs work
    }

    
    /**
     * Returns the user to the menu screen after the game ends.
     * Triggered after the "Return" button is pressed.
     */
    public void returnToMenu() {
        remove(game);
        menu = new MenuPanel(this);
        add(menu);

        revalidate(); // updates layout
        repaint();
    }

}