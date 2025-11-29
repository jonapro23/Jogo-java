import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.sql.Connection;
import java.sql.PreparedStatement;

class PainelDoJogo extends JPanel  implements Runnable, KeyListener { // JPanel = onde o jogo é desenhado, e implementa
    // Runnable = permite rodar um loop do jpgp em uma Thread         // Runnable e KeyListener
    //KeyListener = capturar teclas do teclado

    //variaveis principais
    private final int tilesX; // tiles = quadrados, a tela do jogo é formada por quadrados
    private final int tilesY; // tiles = quadrados, a tela do jogo é formada por quadrados
    private final int tileSize; // é o tamanho de cada pixel
    private final int screenWidth; // tamanho da tela real
    private final int screenHeight; // tamanho da tela real

    private int[][] map; // map = matriz de 50 x 50 representando o mapa
    private final int mapWidth = 50;
    private final int mapHeight = 50;

    private Jogador player;         // Agora o player é uma subclasse de Entity
                                    // e tmb é o jogador controlado pelo player

    private boolean up, down, left, right; // flags para ver se o jogador esta apertando WASD

    private int camX, camY; // A camera q segue o jogador

    // os dois codigos abaixo sao Thread do loop do jogo.
    private Thread thread;
    private boolean running = false;


    private BufferedImage backBuffer; // é o desenho pronto antes de renderizar na tela (ele evita piscadas na tela)

    //  CONSTRUTOR  // configura tudo
    public PainelDoJogo(int tilesX, int tilesY, int tileSize) {
        this.tilesX = tilesX;
        this.tilesY = tilesY;
        this.tileSize = tileSize;                  //esses 5 sao pra configurar o tamanho da tela
        this.screenWidth = tilesX * tileSize;
        this.screenHeight = tilesY * tileSize;

        setPreferredSize(new Dimension(screenWidth, screenHeight));
        setFocusable(true);
        addKeyListener(this); //Adiciona o KeyListener

        initMap(); //Aqui é o codigo pra criar o mapa
        spawnPlayer(); // aqui é aonde cria o player

        backBuffer = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB); // aqui cria o backbuffer
    }
    private void update(double dt) { // Aqui é aonde le os movimentos do personagem
        double dx = 0;
        double dy = 0;

        if (up) dy -= 1; //aqui le as teclas
        if (down) dy += 1; //aqui le as teclas
        if (left) dx -= 1; //aqui le as teclas
        if (right) dx += 1;//aqui le as teclas

        if (dx != 0 && dy != 0) {
            double inv = 1 / Math.sqrt(2);
            dx *= inv; //normaliza o movimento diagonal
            dy *= inv; //normaliza o movimento diagonal


        }

        double nextX = player.getX() + dx * player.getSpeed() * dt; //Aqui calcula qual a proxima posição do personagem
        double nextY = player.getY() + dy * player.getSpeed() * dt; //Aqui calcula qual a proxima posição do personagem

        //Aqui é o teste de colisão
        boolean moved = false;

        if (!collides(nextX, player.getY(), player.getSize())) {
            player.setX(nextX);
            moved = true;
        }
        if (!collides(player.getX(), nextY, player.getSize())) {
            player.setY(nextY);
            moved = true;
        }

        updateCamera(); //Atualiza a camera que move o mapa
    }
    private void initMap() { //Criar o mapa
        map = new int[mapHeight][mapWidth]; // preenche bordas -> paredes (1), interior -> chão(0) e algumas paredes extras para teste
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
        player = new Jogador(3 * tileSize, 3 * tileSize, pSize, 150,0); // cria o jogador
                             //posição = tile 3,3
                             //tamanho = 60%
                             //velocidade = 150
                             //passos = 0
    }

    public void startGame() { //Cria a thread e inicia o jogo
        if (thread == null) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    @Override
    public void run() { // tem a função de ficar rodando o jogo
        long last = System.nanoTime();
        final double ns = 1_000_000_000.0;

        while (running) {
            long now = System.nanoTime();
            double dt = (now - last) / ns;
            last = now;

            update(dt); //Atualiza o jogo, (dt = delta time(tempo em frames))
            render();  // Desenha o jogo
            //isso cria um loop infinito

            try {
                Thread.sleep(2);
            } catch (Exception ignored) {
            }
        }
    }



    private boolean collides(double worldX, double worldY, int size) { // Detectar colisão com paredes
        //converte posição do jogador de pixels -> tile
        // se for 1 -> colisão
        // se for fora do mapa -> colisão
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

    private void updateCamera() { //faz a camera seguir o jogador em sair do mapa
        camX = (int) (player.getX() + player.getSize() / 2 - screenWidth / 2.0);
        camY = (int) (player.getY() + player.getSize() / 2 - screenHeight / 2.0);

        camX = Math.max(0, Math.min(camX, mapWidth * tileSize - screenWidth));
        camY = Math.max(0, Math.min(camY, mapHeight * tileSize - screenHeight));
    }




    @Override
    public void keyTyped(KeyEvent e) {
    }

    private void render() { // desenha absolutamente tudo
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

                if (map[y][x] == 1) { // Cor das paredes do mapa
                    g2.setColor(new Color(1, 1, 2));
                    g2.fillRect(sx, sy, tileSize, tileSize);
                } else { // cor do fundo do mapa
                    g2.setColor(new Color(103, 103, 83));
                    g2.fillRect(sx, sy, tileSize, tileSize);
                }
            }
        }

        // Desenhar jogador
        player.draw(g2, camX, camY);



        //  HUD  – Painel de Passos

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

    @Override
    public void keyPressed(KeyEvent e) {
        int c = e.getKeyCode();
        boolean moved = false;

        if (c == KeyEvent.VK_W) { up = true; moved = true; }
        if (c == KeyEvent.VK_S) { down = true; moved = true; }
        if (c == KeyEvent.VK_A) { left = true; moved = true; }
        if (c == KeyEvent.VK_D) { right = true; moved = true; }

        if (moved) {
            // Incrementa passos
            player.incrementSteps();

            // Atualiza no banco em uma thread separada
            new Thread(() -> {
                try {
                    JogadorDAO dao = new JogadorDAO();
                    dao.atualizarPassos(player.getId(), player.getSteps(), player.getX(), player.getY());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }).start();
        }
    }


    public void atualizarPassos(int id, int passos, double x, double y) {
        String sql = "UPDATE player SET passos = ?, x = ?, y = ?, atualizado_em = CURRENT_TIMESTAMP WHERE id = ?";

        try (Connection c = FatorConexão.getConnection();
             PreparedStatement stmt = c.prepareStatement(sql)) {

            stmt.setInt(1, passos);
            stmt.setDouble(2, x);
            stmt.setDouble(3, y);
            stmt.setInt(4, id);

            stmt.executeUpdate();
            System.out.println("Passos do jogador atualizados: " + passos);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    @Override
    protected void paintComponent(Graphics g) { //Apenas desenha o backbuffer na tela
        super.paintComponent(g);
        g.drawImage(backBuffer, 0,0, null);
    }

    }
