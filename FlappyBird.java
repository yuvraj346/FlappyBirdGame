import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
 int boardwidth = 360;
 int boardheight = 640;

 Image backgroundimg;
 Image birdimg;
 Image toppipeimg;
 Image bottompipeimg;

 int birdx = boardwidth/8;
 int birdy = boardwidth/2;
 int birdwidth = 34;
 int birdhight = 24;

 class Bird{
   int x = birdx;
   int y = birdy;
   int width = birdwidth;
   int height = birdhight;
   Image img;

   Bird(Image img)
   {
      this.img = img;
   }
 }

 //pipes 
 int pipex = boardwidth;
 int pipey = 0;
 int pipewidth = 64;
 int pipeheight = 512;

 class Pipe{
   int x = pipex;
   int y = pipey;
   int width = pipewidth;
   int height = pipeheight;
   Image img;
   
   boolean passed = false;
   Pipe(Image img)
   {
      this.img = img;
   }

 }

 //game logic
 Bird bird;
 // bird velocity
 int velocitx = -4;
    int velocityY = 0;  //up = -y, down = +y
    int gravity = 1;

    ArrayList<Pipe>
 pipes;     

 Random random = new Random();
 Timer gameloop;
 Timer placepipesTimer;

 boolean gameover = false;

 double score = 0;



 

 FlappyBird()
 {
    setPreferredSize(new Dimension(boardwidth, boardheight));

    setFocusable(true);
    addKeyListener(this);
   
   backgroundimg = new ImageIcon("flappybirdbg.png").getImage();

   birdimg = new ImageIcon("flappybird.png").getImage();
   toppipeimg = new ImageIcon("toppipe.png").getImage();
   bottompipeimg = new ImageIcon("bottompipe.png").getImage();
    bird = new Bird(birdimg);
    pipes = new ArrayList<Pipe>();

    placepipesTimer = new Timer(1500, new ActionListener() {
       public void actionPerformed(ActionEvent e)
       {
         placepipes();
       }      
    });

    placepipesTimer.start();
    //game timer
    gameloop = new Timer(1000/60, this); 
  gameloop.start();
 }

 public void placepipes()
 {
   int randompipey = (int)(pipey - pipeheight/4 - Math.random() * (pipeheight/2));
   int openingspace = boardheight/4;

   
   Pipe toppipe = new Pipe(toppipeimg);
   toppipe.y = randompipey;
   pipes.add(toppipe);
   Pipe bottomPipe = new Pipe(bottompipeimg);
   bottomPipe.y = toppipe.y + pipeheight + openingspace;
   pipes.add(bottomPipe);


 }

 public void paintComponent(Graphics g)
 {
    super.paintComponent(g);
    draw(g);
 }

    public void draw(Graphics g)
    {
        g.drawImage(backgroundimg, 0, 0, boardwidth, boardheight, null);
        
        //bird
        g.drawImage(bird.img, birdx, birdy, bird.width, bird.height, null);
       
        //pipe
        for(int i=0; i<pipes.size();i++)
        {
            Pipe pipe = pipes.get(i);
            g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
        }   
        
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 32));
        if(gameover)
        {
         g.drawString("Game over : "+String.valueOf((int) score), 10, 35);
        }

        else
        {
         g.drawString(String.valueOf((int) score ), 10, 35);
        }
      }

      public void move()
      {
         //bird  
        velocityY += gravity; //  for jump and down
         bird.y += velocityY;
         birdy = bird.y;
         bird.y = Math.max(bird.y, 0);

         //pipe
         for(int i=0;i<pipes.size(); i++)
         {
            Pipe pipe = pipes.get(i);
            pipe.x += velocitx;

            if(!pipe.passed && bird.x > pipe.x + pipe.width)
            {
               pipe.passed = true;
               score += 0.5;
            }

            if(collision(bird, pipe))
            {
               gameover = true;
            }
         }

         if(bird.y > boardheight)
         {
            gameover  = true;
         }
          
      }

      public boolean collision(Bird a, Pipe b)
      {
           return a.x < b.x + b.width && a.x + a.width > b.x 
           && a.y < b.y + b.height && 
           a.y + a.height > b.y;
      }

   @Override
   public void actionPerformed(ActionEvent e) {
      move();
      repaint();
      if(gameover)
      {
         placepipesTimer.stop();
         gameloop.stop();
      }

   }



   @Override
   public void keyPressed(KeyEvent e) {
       if(e.getKeyCode() == KeyEvent.VK_SPACE )
       {
         velocityY = -9;

       }
   }



   @Override
   public void keyTyped(KeyEvent e) {
    
   }
   @Override
   public void keyReleased(KeyEvent e) {
     
   }
    
}

// by yuvraj the great 
