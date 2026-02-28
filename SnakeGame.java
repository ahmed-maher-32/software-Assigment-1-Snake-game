import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;


public class SnakeGame extends JPanel implements ActionListener, KeyListener {


    private class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }

    }

    int boardwidth;
int boardheight;
int tile_size=25;
Tile snakehead;
ArrayList<Tile> snakebody;
Tile food;
Random random;

//logic
Timer loop;
int velocityx;
int velocityy;
boolean gameover=false;





SnakeGame(int boardwidth,int boardheight) {
    this.boardwidth=boardwidth;
    this.boardheight=boardheight;
    setBackground(Color.black);
    setPreferredSize(new Dimension(boardwidth,boardheight));
    addKeyListener(this);
    setFocusable(true);

    snakehead=new Tile(5,5);
    snakebody=new ArrayList<Tile>();
    food=new Tile(10,10);
    random=new Random();
    foodplace();
    loop=new Timer(100,this);
    loop.start();

    velocityx=0;
    velocityy=0;

}

public void paint(Graphics g){
    super.paint(g);
    draw(g);
}

public void draw(Graphics g){
    /*grid
    for(int i=0;i<boardwidth/tile_size;i++){
        g.drawLine(i*tile_size,0,i*tile_size,boardheight);
        g.drawLine(0,i*tile_size,boardwidth,i*tile_size);
    }*/



    //the food
     g.setColor(Color.red);
    g.fillRect(food.x*tile_size,food.y*tile_size,tile_size,tile_size);


    //the snake
    g.setColor(Color.green);
    g.fillRect(snakehead.x*tile_size,snakehead.y*tile_size,tile_size,tile_size);



    //body
   for(int i=0;i<snakebody.size();i++){
       Tile snakepart=snakebody.get(i);
       g.fillRect(snakepart.x*tile_size,snakepart.y*tile_size,tile_size,tile_size);
   }

   //visual score
    g.setFont(new Font("Arial",Font.PLAIN,16));
        if(gameover){
        g.setColor(Color.red);
        g.drawString("GAME OVER: "+String.valueOf(snakebody.size()),tile_size-16,tile_size);}
        else{
            g.drawString("score: "+ String.valueOf(snakebody.size()),tile_size-16,tile_size);
    }
}


public void foodplace(){
  food.x=random.nextInt(boardwidth/tile_size);
  food.y=random.nextInt(boardheight/tile_size);
}

public void move(){
    //eating
    if (collision(snakehead,food)){
        snakebody.add(new Tile(food.x,food.y));
        foodplace();
    }

    //snakebody
    for(int i=snakebody.size()-1;i>=0;i--){
        Tile snakepart=snakebody.get(i);
        if(i==0){
            snakepart.x=snakehead.x;
            snakepart.y=snakehead.y;
        }
        else{
            Tile prevsnakepart=snakebody.get(i-1);
            snakepart.x=prevsnakepart.x;
            snakepart.y=prevsnakepart.y;

        }

    }

    //snake
    snakehead.x+=velocityx;
    snakehead.y+=velocityy;


 for(int i=0;i<snakebody.size();i++){
     Tile snakepart=snakebody.get(i);
     if (collision(snakepart,snakehead)){
         gameover=true;
     }

     if (snakehead.x*tile_size<0||snakehead.x*tile_size>boardwidth||snakehead.y*tile_size<0||snakehead.y*tile_size>boardheight){
         gameover=true;
     }
 }




}

public boolean collision(Tile t1,Tile t2){

    return t1.x==t2.x&&t1.y==t2.y;
}












@Override
public void actionPerformed(ActionEvent e) {
    move();
    repaint();//make draw repeat every 100ms
    if(gameover){
        loop.stop();
    }
    }

    @Override
    public void keyPressed(KeyEvent e) {
    if(e.getKeyCode()==KeyEvent.VK_UP&&velocityy!=1){
        velocityy=-1;
        velocityx=0;
    }
    else if(e.getKeyCode()==KeyEvent.VK_DOWN&&velocityy!=-1){
        velocityy=1;
        velocityx=0;
    }
    else if(e.getKeyCode()==KeyEvent.VK_LEFT&& velocityx!=1){
        velocityx=-1;
        velocityy=0;
    }
    else if(e.getKeyCode()==KeyEvent.VK_RIGHT&& velocityx!=-1){
        velocityx=1;
        velocityy=0;
    }
    }



    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}



}
