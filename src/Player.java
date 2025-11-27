import java.awt.*;

public class Player extends Entity {
    private int id;         // ID do jogador no banco
    private String name;
    private int hp;
    private int steps;

    // Construtor completo
    public Player(int id, String name, int hp, int steps, double x, double y, int size, double speed) {
        super(x, y, size, speed);
        this.id = id;
        this.name = name;
        this.hp = hp;
        this.steps = steps;
    }

    // Construtor sem ID (para novos jogadores)
    public Player(String name, int hp, int steps, double x, double y, int size, double speed) {
        super(x, y, size, speed);
        this.name = name;
        this.hp = hp;
        this.steps = steps;
    }

    // Construtor com ints para facilitar criação
    public Player(String name, int hp, int steps, int x, int y, int size) {
        super((double)x, (double)y, size, 5.0); // speed padrão
        this.name = name;
        this.hp = hp;
        this.steps = steps;
    }

    // Construtor simples
    public Player(double x, double y, int size, double speed){
        super(x, y, size, speed);
        this.name = "Player";
        this.hp = 100;
        this.steps = 0;
    }

    // ---------- GETTERS ---------- //
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getSteps() {
        return steps;
    }

    // ---------- SETTERS ---------- //
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    // Incrementa os passos
    public void incrementSteps() {
        this.steps++;
    }

    // ---------- DESENHO ---------- //
    @Override
    public void draw(Graphics2D g, int camX, int camY) {
        int drawX = (int) getX() - camX;
        int drawY = (int) getY() - camY;

        g.setColor(new Color(204, 34, 34));
        g.fillOval(drawX, drawY, getSize(), getSize());
    }
}


