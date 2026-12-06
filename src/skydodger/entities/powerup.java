package skydodger.entities;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;
public class powerup extends gameentity {
    private int panelwidth;
    private int panelheight;
    private Random random;
    public powerup(int x, int y, int size, int speed, int panelwidth, int panelheight) {
     super(x, y, size, size, speed);
        this.panelwidth = panelwidth;
        this.panelheight = panelheight;
        this.random = new Random();
    }
    @Override
       public void update() {
        if (!isactive()) {
            return;
        }
        sety(gety() + getspeed());
          if (gety() > panelheight) {
            setactive(false);
    }
    }
        public void spawn() {
     int maxx = Math.max(1, panelwidth - getwidth());
        setx(random.nextInt(maxx));
         sety(-getheight() - random.nextInt(120));
        setactive(true);
    }
    @Override
    public void draw(Graphics2D g2d) {
        if (!isactive()) {
            return;
        }
        g2d.setColor(Color.CYAN);
        g2d.fillRect(getx(), gety(), getwidth(), getheight());
        g2d.setColor(Color.WHITE);
        g2d.drawRect(getx(), gety(), getwidth(), getheight());
    }
    @Override
    public Rectangle getbounds() {
        return new Rectangle(getx(), gety(), getwidth(), getheight());
    }
}
