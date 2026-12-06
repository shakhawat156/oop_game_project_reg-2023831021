package skydodger.entities;
public abstract class gameentity implements drawable, collidable {
    private int x;
     private int y;
     private int width;
   private int height;
     private int speed;
    private boolean active;
    public gameentity(int x, int y, int width, int height, int speed) {
     this.x = x;
        this.y = y;
    this.width = width;
    this.height = height;
    this.speed = speed;
    this.active = true;
    }
     public abstract void update();
    public int getx() {
    return x;
    }
     public void setx(int x) {
        this.x = x;
    }
     public int gety() {
        return y;
    }
    public void sety(int y) {
     this.y = y;
    }
    public int getwidth() {
    return width;
    }
    public void setwidth(int width) {
        this.width = width;
    }
    public int getheight() {
        return height;
    }
    public void setheight(int height) {
        this.height = height;
    }
    public int getspeed() {
        return speed;
    }
    public void setspeed(int speed) {
        this.speed = speed;
    }
    public boolean isactive() {
     return active;
    }
    public void setactive(boolean active) {
    this.active = active;
    }
}