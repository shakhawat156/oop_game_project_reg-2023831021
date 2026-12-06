package skydodger.entities;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;
public class coin extends gameentity {
    private int panelwidth;
    private int panelheight;
    private int value;
    private Random random;
    public coin(int x, int y, int size, int speed, int value, int panelwidth, int panelheight) {
        super(x, y, size, size, speed);
        this.value = value;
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
            respawn();
        }
    }
    public void respawn() {
        int maxx = Math.max(1, panelwidth - getwidth());
        setx(random.nextInt(maxx));
        sety(-getheight() - random.nextInt(200));
        setactive(true);
    }
    @Override
    public void draw(Graphics2D g2d) {
        if (!isactive()) {
            return;
        }
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(getx(), gety(), getwidth(), getheight());
        g2d.setColor(Color.ORANGE);
        g2d.drawOval(getx(), gety(), getwidth(), getheight());
    }
    @Override
    public Rectangle getbounds() {
        return new Rectangle(getx(), gety(), getwidth(), getheight());
    }
    public int getvalue() {
        return value;
    }
}