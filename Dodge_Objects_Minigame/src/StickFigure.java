import java.awt.*;

public class StickFigure {
    // Creating the Stick Figure

    /**
     * Draws the stick figure using the given positions, size, and arm direction.
     */
    public void figure(Graphics g, int x, int y, int r, char pos) {
        Graphics2D g2d = (Graphics2D) g;
        

        // Face
        g2d.setColor(Color.WHITE);
        g2d.fillOval(x - r, y - r, r * 2, r * 2);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(x - r, y - r, r * 2, r * 2);

        // Sunglasses
        int eyeWidth = r / 2;
        int eyeHeight = r / 4;
        int gap = r / 6;
        // Left lens
        int leftX = x - gap - eyeWidth;
        int eyeY = y - r / 4;
        g2d.fillRect(leftX, eyeY, eyeWidth, eyeHeight);
        // Right lens
        int rightX = x + gap;
        g2d.fillRect(rightX, eyeY, eyeWidth, eyeHeight);
        // Bridge
        g2d.drawLine(leftX + eyeWidth, eyeY + eyeHeight / 2, rightX, eyeY + eyeHeight / 2);

        // Mouth
        int mouthWidth = r/2;
        int mouthHeight = mouthWidth/3;
        int mouthX = x - mouthWidth / 2;
        int mouthY = y + r / 2;
        g2d.drawArc(mouthX, mouthY, mouthWidth, mouthHeight, 180, - 180);

        // Torso
        int torsoLength = r * 2;
        int torsoTop = y + r;
        int torsoBottom = torsoTop + torsoLength;
        g2d.drawLine(x, torsoTop, x, torsoBottom);

        // Arms
        int rightArmY = torsoTop + r;
        int leftArmY = torsoTop + r;
        int armLength = torsoLength*3/4;
        // Angles of Arms
        int leftStart = 90;
        int leftEnd = 90;
        int rightStart = 90;
        int rightEnd = -90;

        if (pos == 'r') {
            // Right arm turns up
            rightStart = 270;
            rightEnd = 90;
            rightArmY = torsoTop - r/2;
        } else if (pos == 'l') {
            // left arm turns up
            leftStart = 270;
            leftEnd = -90;
            leftArmY = torsoTop -r/2;
        }
        // Right Arm
        g2d.drawArc(x - r/4, rightArmY, r/2, armLength, rightStart, rightEnd);
        // Left Arm
        g2d.drawArc(x - r/4, leftArmY, r/2, armLength, leftStart, leftEnd);
        
        // Legs
        int legLength = r * 2;
        // Right Leg
        g2d.drawArc(x - r*3/8, torsoBottom, r*3/4, legLength, 90, - 90);
        // Left Leg
        g2d.drawArc(x - r*3/8, torsoBottom, r*3/4, legLength, 90, 90);
    }

}