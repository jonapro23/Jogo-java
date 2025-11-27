import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;

class GamePanel extends JPanel implements Runnable, KeyListener {

    private final int tilesX;
    private final int tilesY;
    private final int tileSize;
    private final int screenWidth;
    private final int screenHeight;

    private int[][] map;
    private final int mapWidth = 50;
    private final int mapHeight = 50;

    private Player player;         // Agora o player é uma subclasse de Entity

    private boolean up, down, left, right;

    private int camX, camY;

    private Thread thread;
    private boolean running = false;


    private BufferedImage backBuffer;

    public GamePanel(int tilesX, int tilesY, int tileSize) {
        this.tilesX = tilesX;
        this.tilesY = tilesY;
        this.tileSize = tileSize;
        this.screenWidth = tilesX * tileSize;
        this.screenHeight = tilesY * tileSize;

        setPreferredSize(new Dimension(screenWidth, screenHeight));
        setFocusable(true);
        addKeyListener(this);

        initMap();
        spawnPlayer();

        backBuffer = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
    }
    private void update(double dt) {
        double dx = 0;
        double dy = 0;

        if (up) dy -= 1;
        if (down) dy += 1;
        if (left) dx -= 1;
        if (right) dx += 1;

        if (dx != 0 && dy != 0) {
            double inv = 1 / Math.sqrt(2);
            dx *= inv;
            dy *= inv;
        }

        double nextX = player.getX() + dx * player.getSpeed() * dt;
        double nextY = player.getY() + dy * player.getSpeed() * dt;

        boolean moved = false;

        if (!collides(nextX, player.getY(), player.getSize())) {
            player.setX(nextX);
            moved = true;
        }
        if (!collides(player.getX(), nextY, player.getSize())) {
            player.setY(nextY);
            moved = true;
        }

        updateCamera();
    }
    private void initMap() {
        map = new int[mapHeight][mapWidth];
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (x == 0 || y == 0 || x == mapWidth - 1 || y == mapHeight - 1) {
                    map[y][x] = 1;
                } else {
                    map[y][x] = 0;
                }
            }
        }
        for (int y = 5; y < 10; y++) map[y][8] = 1;
        for (int x = 12; x < 18; x++) map[10][x] = 1;
    }

    private void spawnPlayer() {
        int pSize = (int) (tileSize * 0.6);
        player = new Player(3 * tileSize, 3 * tileSize, pSize, 150);
    }

    public void startGame() {
        if (thread == null) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    @Override
    public void run() {
        long last = System.nanoTime();
        final double ns = 1_000_000_000.0;

        while (running) {
            long now = System.nanoTime();
            double dt = (now - last) / ns;
            last = now;

            update(dt);
            render();

            try {
                Thread.sleep(2);
            } catch (Exception ignored) {
            }
        }
    }



    private boolean collides(double worldX, double worldY, int size) {
        int left = (int) (worldX / tileSize);
        int right = (int) ((worldX + size - 1) / tileSize);
        int top = (int) (worldY / tileSize);
        int bottom = (int) ((worldY + size - 1) / tileSize);

        for (int y = top; y <= bottom; y++) {
            for (int x = left; x <= right; x++) {
                if (x < 0 || y < 0 || x >= mapWidth || y >= mapHeight) return true;
                if (map[y][x] == 1) return true;
            }
        }
        return false;
    }

    private void updateCamera() {
        camX = (int) (player.getX() + player.getSize() / 2 - screenWidth / 2.0);
        camY = (int) (player.getY() + player.getSize() / 2 - screenHeight / 2.0);

        camX = Math.max(0, Math.min(camX, mapWidth * tileSize - screenWidth));
        camY = Math.max(0, Math.min(camY, mapHeight * tileSize - screenHeight));
    }




    @Override
    public void keyTyped(KeyEvent e) {
    }

    private void render() {
        Graphics2D g2 = backBuffer.createGraphics();

        // Fundo
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, screenWidth, screenHeight);

        // Desenhar tiles do mapa
        int startX = camX / tileSize;
        int startY = camY / tileSize;
        int endX = (camX + screenWidth) / tileSize;
        int endY = (camY + screenHeight) / tileSize;

        for (int y = startY; y <= endY; y++) {
            for (int x = startX; x <= endX; x++) {
                int sx = x * tileSize - camX;
                int sy = y * tileSize - camY;

                if (x < 0 || y < 0 || x >= mapWidth || y >= mapHeight) continue;

                if (map[y][x] == 1) {
                    g2.setColor(new Color(1, 1, 2));
                    g2.fillRect(sx, sy, tileSize, tileSize);
                } else {
                    g2.setColor(new Color(103, 103, 83));
                    g2.fillRect(sx, sy, tileSize, tileSize);
                }
            }
        }

        // Desenhar jogador
        player.draw(g2, camX, camY);


        // *************************************
        // 🔥 HUD Bonito – Painel de Passos
        // *************************************

        int hudWidth = 160;
        int hudHeight = 40;

        // Fundo semi-transparente
        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRoundRect(10, 10, hudWidth, hudHeight, 15, 15);

        // Borda
        g2.setColor(new Color(255, 255, 255, 180));
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(10, 10, hudWidth, hudHeight, 15, 15);

        // Texto
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Passos: " + player.getSteps(), 25, 35);


        // *************************************

        g2.dispose();
        Graphics g = getGraphics();
        if (g != null) {
            g.drawImage(backBuffer, 0, 0, null);
            g.dispose();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int c = e.getKeyCode();
        if (c == KeyEvent.VK_W) up = false;
        if (c == KeyEvent.VK_S) down = false;
        if (c == KeyEvent.VK_A) left = false;
        if (c == KeyEvent.VK_D) right = false;
    }

    public void keyPressed(KeyEvent e) {
        int c = e.getKeyCode();
        boolean moved = false;

        if (c == KeyEvent.VK_W) {
            up = true;
            moved = true;
        }
        if (c == KeyEvent.VK_S) {
            down = true;
            moved = true;
        }
        if (c == KeyEvent.VK_A) {
            left = true;
            moved = true;
        }
        if (c == KeyEvent.VK_D) {
            right = true;
            moved = true;
        }

        // 🔹 Incrementa 1 passo por tecla pressionada e salva no banco
        if (moved) {
            player.incrementSteps();

            new Thread(() -> {
                PlayerDAO dao = new PlayerDAO();
                dao.save(player);
            }).start();
        }
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backBuffer, 0,0, null);
    }

}
