package skydodger.entities;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;
public class obstacle extends gameentity {
    private int panelwidth;
    private int panelheight;
    private Random random;
    public obstacle(int x, int y, int width, int height, int speed, int panelwidth, int panelheight) {
        super(x, y, width, height, speed);
        this.panelwidth = panelwidth;
        this.panelheight = panelheight;
        this.random = new Random();
    }
    @Override
    public void update() {
        sety(gety() + getspeed());
        if (gety() > panelheight) {
            respawn();
        }
    }
    public void respawn() {
        int maxx = Math.max(1, panelwidth - getwidth());
        setx(random.nextInt(maxx));
     sety(-getheight() - random.nextInt(150));
        setactive(true);
    }
    @Override
    public void draw(Graphics2D g2d) {
     if (!isactive()) {
            return;
        }
        g2d.setColor(Color.RED);
        g2d.fillRect(getx(), gety(), getwidth(), getheight());
    }
    @Override
    public Rectangle getbounds() {
        return new Rectangle(getx(), gety(), getwidth(), getheight());
    }
}