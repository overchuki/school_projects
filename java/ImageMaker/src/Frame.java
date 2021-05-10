import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Frame extends JFrame {

    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int)screenSize.getWidth();
    private int height = (int)screenSize.getHeight();

    private static BufferedImage image;

    private MyGraphics graphics;

    public Frame(){
        setTitle("Lol");
        setLayout(null);
        setSize(width+20,height-110);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        graphics=new MyGraphics();
        setContentPane(graphics);
        graphics.repaint();

        setVisible(true);
    }

    public static void main(String[] args){
        try{
            image= ImageIO.read(new File("Images/newJack.jpg"));
        }catch (IOException e){
            System.out.println(e);
        }
        new Frame();
    }

    private class MyGraphics extends JComponent{
        @Override
        public void paint(Graphics g){
            Graphics2D g2 = (Graphics2D) g;

            for(int i = 0;i<14;i++){
                for(int j = 0;j<35;j++){
                    g2.drawImage(image,(int)(image.getWidth()*0.05)*j,(int)(image.getHeight()*0.05)*i, (int)(image.getWidth()*0.05),(int)(image.getHeight()*0.05),null);
                }
            }
        }
    }
}