import javax.swing.JFrame;

public class App
{
    public static void main(String args[]) throws Exception
    {
        int boardwidth=600;
        int boardheight=600;
        JFrame frame=new JFrame("Snake");
        frame.setSize(boardwidth,boardheight);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        SnakeGame snake=new SnakeGame(boardwidth, boardheight);
        frame.add(snake);
        frame.pack();
        snake.requestFocus(); 
    }
}   