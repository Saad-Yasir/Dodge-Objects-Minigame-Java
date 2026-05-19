public class Project2Runner {
    
    /*
     * 
     ******** Project Description ********
     * 
     * Describe in plain English the overall program/program in a paragraph or 2.
     * 
     * My project is a minigame where the user has to use left and
     * right arrow keys to move the stick figure in order to dodge incoming objects from the sky. 
     * The menu displays two buttons: "Start" and "Instructions". Selecting the instructions button
     * shows a label displaying information about the game and how to play it.
     * Selecting the start button begins the game. If the stick figure collides with one of the objects,
     * the user is presented with "GAME OVER!" and an option to return to menu.
     * After reaching a score of 1000, the user will have won the game and will also
     * be prompted with "YOU WIN!", along with the option to return to menu.
     * Hold the left and right arrow keys to move the stick figure.
     * Note: Maximizing the window makes the game easier due to more space to dodge.
     */

    public static void main(String[] args) {
        new MiniGame();
    }
}
