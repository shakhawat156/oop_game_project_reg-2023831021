package skydodger.entities;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
public class player extends gameentity {
    private boolean movingleft;
     private boolean movingright;
    private int panelwidth;
     private boolean shielded;
    public player(int x, int y, int width, int height, int speed, int panelwidth) {
     super(x, y, width, height, speed);
        this.panelwidth = panelwidth;
    this.movingleft = false;
    this.movingright = false;
     this.shielded = false;
    }
    @Override
    public void update() {
         int nextx = getx();
     if (movingleft) {
            nextx -= getspeed();
    }
        if (movingright) {
            nextx += getspeed();
    }
    if (nextx < 0) {
            nextx = 0;
        }
    if (nextx + getwidth() > panelwidth) {
            nextx = panelwidth - getwidth();
      }
     setx(nextx);
    }
    @Override
    public void draw(Graphics2D g2d) {
     g2d.setColor(shielded ? Color.CYAN : Color.GREEN);
     g2d.fillRoundRect(getx(), gety(), getwidth(), getheight(), 12, 12);
     if (shielded) {
          g2d.setColor(Color.WHITE);
           g2d.drawOval(getx() - 5, gety() - 5, getwidth() + 10, getheight() + 10);
        }
    }
    @Override
    public Rectangle getbounds() {
        return new Rectangle(getx(), gety(), getwidth(), getheight());
    }
    public void setmovingleft(boolean movingleft) {
        this.movingleft = movingleft;
    }
    public void setmovingright(boolean movingright) {
        this.movingright = movingright;
    }
    public boolean isshielded() {
        return shielded;
    }
    public void setshielded(boolean shielded) {
        this.shielded = shielded;
    }
    public void resetposition(int x, int y) {
      setx(x);
     sety(y);
     movingleft = false;
     movingright = false;
      shielded = false;
    }
}
