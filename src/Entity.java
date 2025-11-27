import java.awt.*;

//--------------------------------------------- // CLASSE ABSTRATA - SUPERCLASSE //--------------------------------------------- //
abstract class Entity {
    private double speed;
    private int size;
    private double x;
    private double y;  // posição private int size; // tamanho private double speed;  // velocidade
    private int steps;

    public Entity(double x, double y, int size, double speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
    }
    // GETTERS E SETTERS (ENCAPSULAMENTO)
    public double getX() { return x; }
    public double getY() { return y; }
    public int getSize() { return size; }
    public double getSpeed() { return speed; }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setSize(int size) { this.size = size; }
    public void setSpeed(double speed) { this.speed = speed; }
    public void setSteps(int steps) {
        this.steps = steps;
    }

    public abstract void draw(Graphics2D g, int camX, int camY);



}
