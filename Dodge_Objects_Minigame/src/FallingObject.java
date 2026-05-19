import java.awt.*;

public class FallingObject {
    // Represents object falling from the top of the screen

    // Private Attributes
    private int x; // x position of object
    private int y; // y position of object
    private int size; // size of object
    private int speed; // speed of object as it falls
    private char type; // determines what type of object

    /**
     * Constructs a falling object with positions, size, speed, and type
     * and initializes object's properties when created.
     */
    public FallingObject(int x, int y, int size, int speed, char type) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.type = type;
    }

    /**
     * Draws the falling object on the screen using different shapes
     * based on its type (banana, square, circle, or triangle).
     */
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        
        // Banana:
        if (type == 'b') { 
            g2d.setColor(Color.YELLOW);
            g2d.fillArc(x, y, size, size, 30, 120);
            g2d.setColor(Color.BLACK);
            g2d.drawArc(x, y, size, size, 30, 120); // To create a nice outline
        // Square:
        } else if (type == 's') {
            g2d.setColor(Color.ORANGE);
            g2d.fillRect(x, y, size, size);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, y, size, size);
        // Circle
        } else if (type == 'c') {
            g2d.setColor(Color.MAGENTA);
            g2d.fillOval(x, y, size, size);
            g2d.setColor(Color.BLACK);
            g2d.drawOval(x, y, size, size);
        // Triangle:
        } else {
            int[] xPoints = {x, x + size/2, x + size};
            int[] yPoints = {y + size, y, y + size};
            g2d.setColor(Color.GREEN);
            g2d.fillPolygon(xPoints, yPoints, 3);
            g2d.setColor(Color.BLACK);
            g2d.drawPolygon(xPoints, yPoints, 3);
        }
    }

    /**
     * Updates the object's position by moving it downward based on its speed.
     * Method is called repeatedly to animate the falling objects.
     */
    public void move() {
        y += speed;
    }

    /**
     * Checks whether the object has moved beyond the bottom of the screen.
     * This method will be called to check whether an object should be removed.
     */
    public boolean isOffScreen(int height) {
        return y > height;
    }

    /**
     * Returns a rectangular hitbox which is later used for collision detection between 
     * the object and the stick figure.
     */
    public Rectangle getHitBox() {
        return new Rectangle(x, y, size, size);
    }
}