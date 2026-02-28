import javax.swing.*;
public class App {
    public static void main(String[] args) {
        int boardheight=600;
        int boardwidth=600;
        JFrame frame=new JFrame("Snake Game");
        frame.setVisible(true);
        frame.setSize(boardwidth,boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SnakeGame snakeGame=new SnakeGame(boardwidth,boardheight);
        frame.add(snakeGame);
        frame.pack();
        snakeGame.requestFocus();
    }
}
