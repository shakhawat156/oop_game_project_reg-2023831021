package skydodger.entities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;
public class gamepanel extends JPanel implements ActionListener, KeyListener {
    public static final int panelwidth = 600;
    public static final int panelheight = 750;
    private String state = "menu";
    private int score = 0;
    private int shieldtime = 0;
    private int cooldown = 240;
    private player p;
    private List<obstacle> obstacles = new ArrayList<>();
    private List<coin> coins = new ArrayList<>();
    private powerup power;
    private Random rand = new Random();
    public gamepanel() {
        setPreferredSize(new Dimension(panelwidth, panelheight));
        setBackground(new Color(15, 23, 42));
        setFocusable(true);
        addKeyListener(this);
        initgame();
        new Timer(16, this).start();
    }
    private void initgame() {
        score = 0;
        shieldtime = 0;
        cooldown = 240;
        p = new player(panelwidth / 2 - 22, panelheight - 74, 44, 44, 7, panelwidth);
        obstacles.clear();
        coins.clear();
        for (int i = 0; i < 4; i++) {
            obstacles.add(new obstacle(rand.nextInt(panelwidth - 42), -100 - i * 160, 42, 42, 4 + rand.nextInt(3), panelwidth, panelheight));
        }
        for (int i = 0; i < 3; i++) {
            coins.add(new coin(rand.nextInt(panelwidth - 24), -180 - i * 200, 24, 4, 10, panelwidth, panelheight));
        }
        power = new powerup(panelwidth / 2, -80, 28, 4, panelwidth, panelheight);
    }
    private List<gameentity> entities() {
        List<gameentity> list = new ArrayList<>();
        list.add(p);
        list.addAll(obstacles);
        list.addAll(coins);
        list.add(power);
        return list;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!"playing".equals(state)) {
            repaint();
            return;
        }
        for (gameentity ent : entities()) ent.update();
        if (shieldtime > 0 && --shieldtime == 0) p.setshielded(false);
        if (!power.isactive() && --cooldown <= 0) {
            power.spawn();
            cooldown = 360;
        }
        checkcollisions();
        repaint();
    }
    private void checkcollisions() {
        for (obstacle o : obstacles) {
            if (o.isactive() && hit(p, o)) {
                if (p.isshielded()) o.respawn();
                else { state = "gameover"; return; }
            }
        }
        for (coin c : coins) {
            if (c.isactive() && hit(p, c)) { score += c.getvalue(); c.respawn(); }
        }
        if (power.isactive() && hit(p, power)) {
            power.setactive(false);
            p.setshielded(true);
            shieldtime = 300;
        }
    }
    private boolean hit(collidable a, collidable b) {
        return a.getbounds().intersects(b.getbounds());
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        if ("menu".equals(state)) {
            drawcenter(g2d, "SKY DODGER", Color.WHITE, 36, 260);
            drawcenter(g2d, "Press ENTER to Start", Color.GREEN, 22, 340);
            return;
        }
        for (drawable d : new ArrayList<drawable>(entities())) d.draw(g2d);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 32);
        if (p.isshielded()) {
            g2d.setColor(Color.CYAN);
            g2d.drawString("Shield: " + (shieldtime / 60 + 1) + "s", 20, 58);
        }
        if ("gameover".equals(state)) {
            g2d.setColor(new Color(0, 0, 0, 160));
            g2d.fillRect(0, 0, panelwidth, panelheight);
            drawcenter(g2d, "GAME OVER", Color.RED, 38, 270);
            drawcenter(g2d, "Score: " + score + " | Press R to Restart", Color.WHITE, 20, 330);
        }
    }
    private void drawcenter(Graphics2D g2d, String text, Color c, int size, int y) {
        g2d.setColor(c);
        g2d.setFont(new Font("SansSerif", Font.BOLD, size));
        g2d.drawString(text, (panelwidth - g2d.getFontMetrics().stringWidth(text)) / 2, y);
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_A) p.setmovingleft(true);
        if (k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_D) p.setmovingright(true);
        if (("menu".equals(state) && (k == KeyEvent.VK_ENTER || k == KeyEvent.VK_SPACE))
                || ("gameover".equals(state) && (k == KeyEvent.VK_R || k == KeyEvent.VK_ENTER))) {
            initgame();
            state = "playing";
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_A) p.setmovingleft(false);
        if (k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_D) p.setmovingright(false);
    }
    @Override
    public void keyTyped(KeyEvent e) {}
}