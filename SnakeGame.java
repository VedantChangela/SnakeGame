import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener, KeyListener{

  
    private class Tile{
        int x,y;

        Tile(int x,int y)
        {
            this.x=x;
            this.y=y;
        }
    }
    int boardwidth;
    int boardheight;
    int tileSize=25;
    // snake
    Tile snakeHead;
    ArrayList<Tile>snakebody;  
    //food
   Tile food;

   Random r;

   //gamelogic
   Timer gameloop;
   int velox;
   int veloy;

   Boolean gameOver =false;
     
  
    SnakeGame(int w,int h)
    {
        this.boardheight=h;
        this.boardwidth=w;
        setPreferredSize(new Dimension(this.boardwidth,this.boardheight));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);
        snakeHead= new Tile(5,5);
        snakebody=new ArrayList<Tile>();
       
        food=new Tile(10,10);
        r=new Random();
        placefood();
       
       
        velox=0;
        veloy=0; 
       
        gameloop=new Timer(150,this);
        gameloop.start();
    }
   public void paintComponent(Graphics g)
   {
    super.paintComponent(g);
    draw(g);
   }
   public void draw(Graphics g)
   {
    //boxes
    // for(int i=0;i<boardwidth/tileSize;i++)
    // {
    //     g.drawLine(i*tileSize,0,i*tileSize,boardheight);
    //     g.drawLine(0,i*tileSize,boardwidth,i*tileSize);
    // }
    //food color
    g.setColor(Color.RED);
    g.fill3DRect(food.x*25,food.y*25,tileSize,tileSize,true);
    //snake color
    g.setColor(Color.GREEN);
    g.fill3DRect(snakeHead.x*25, snakeHead.y*25, tileSize,tileSize,true );

    //snakebody
    for(int i=0;i<snakebody.size();i++)
    {
        Tile snakepart = snakebody.get(i);
        g.fill3DRect(snakepart.x*25,snakepart.y*25,tileSize,tileSize,true);
    }
    //score
    g.setFont(new Font("Arial",Font.PLAIN,20));
    if(gameOver)
    {
     g.setColor(Color.RED);
     g.drawString("Game Over!! Better Luck Next Time :)",150,260);   
     g.drawString("SCORE:"+ String.valueOf(snakebody.size()),250,300);
    }
    else{
        g.drawString("Score :"+ String.valueOf(snakebody.size()),9,25);   
    }
   } 
    public void placefood()
    {
        food.x=r.nextInt(boardwidth/tileSize);
        food.y=r.nextInt(boardheight/tileSize);
    //    boolean onSnake;
    //     do {
    //         food.x = r.nextInt(boardwidth / tileSize);
    //         food.y = r.nextInt(boardheight / tileSize);
    //         onSnake = false;

        //     for (Tile part : snakebody) {
        //         if (part.x == food.x && part.y == food.y) {
        //             onSnake = true;
        //             break;
        //         }
        //     }
        // } while (onSnake);
    
    }
    public void move()
    {

        if(collision(snakeHead, food))
        {
            snakebody.add(new Tile(food.x,food.y));
            placefood();
        }
        //move snake body
        for(int i=snakebody.size()-1;i>=0;i--)
        {
           Tile snakePart=snakebody.get(i);
           if(i==0)
           {
            snakePart.x=snakeHead.x;
            snakePart.y=snakeHead.y;
           }
           else 
           {
            Tile prevsnakepart=snakebody.get(i-1);
            snakePart.x=prevsnakepart.x;
            snakePart.y=prevsnakepart.y;
           }

        }

        //move snake head
        snakeHead.x=snakeHead.x+velox;
        snakeHead.y=snakeHead.y+veloy;
       //game over condition
        for(int i=0;i<snakebody.size();i++)
        {
            Tile snakePart=snakebody.get(i);
            
            if(collision(snakeHead,snakePart))
            {gameOver=true;}
        }
        if(snakeHead.x*25<0 ||snakeHead.y*25>boardheight   ||snakeHead.x*25>boardwidth  ||snakeHead.y*25<0)
        {
            gameOver=true;
        }
    }
@Override
    public void actionPerformed(ActionEvent e)
    {
        move();
        repaint();
        if(gameOver==true)
        {
            gameloop.stop();
        }
    }
    public boolean collision(Tile t1,Tile t2)
    {
       return t1.x==t2.x && t1.y==t2.y ;
    }
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
 
    @Override
    public void keyPressed(KeyEvent e) 
    {
        if(e.getKeyCode()==KeyEvent.VK_UP && veloy!=1){
        velox=0;
        veloy=-1;
         }
         if(e.getKeyCode()==KeyEvent.VK_DOWN && veloy!=-1)
         {
            velox=0;
            veloy=1;
         }
             if(e.getKeyCode()==KeyEvent.VK_LEFT&& velox!=1)
             {
                velox=-1;
                veloy=0;
             }
             if(e.getKeyCode()==KeyEvent.VK_RIGHT && velox!=-1)
             {
                velox=1;
                veloy=0;
             }
     }
   
}
