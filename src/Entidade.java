import java.awt.*;

//--------------------------------------------- // CLASSE ABSTRATA - SUPERCLASSE //--------------------------------------------- //
abstract class Entidade {
    private double speed;
    private int size;                                                                                          //
    private double x;
    private double y;
    private int steps;
    //CONSTRUTOR
    public Entidade(double x, double y, int size, double speed, int steps) {                                  //
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.steps = steps;
    }        // ------------//------------//---------------//-----------// ---------------------//
    // GETTERS E SETTERS (ENCAPSULAMENTO)
    public double getX() { return x; } //getX = ler posição                                    //
    public double getY() { return y; } //getY = ler posição
    public int getSize() { return size; } //getSize = ler tamanho
    public double getSpeed() { return speed; } //getSpeed = ler velocidade

    public int getSteps() {                                                                     //
        return steps;
    } //getSteps = ler Passos

    public void setX(double x) { this.x = x; } //setX = alterar posição                          //
    public void setY(double y) { this.y = y; } //setY = alterar posição
    public void setSize(int size) { this.size = size; } //setSize = alterar tamanho
    public void setSpeed(double speed) { this.speed = speed; } //setSpeed = alterar velocidade
    public void setSteps(int steps) {
        this.steps = steps;
    } //setSteps = alterar passos           //
    //
        //-------------//-------------------//------------------// ---------------------------//

    //este codigo tem 3 funçoes principais no jogo

    //1: esse codigo obriga todas as entidades a saberem se desenhar.

    //--------pois a classe entidade é abstrata e ela nao sabe como desenhar nada por conta própia.-----//

    //------------mais ela exige que todas as classes filhas (jogador,etc..) implementem um metodo para se desenhar na tela.----------//

    //----ou seja a entidade define as regras e o player definem o desenho concreto----//

    public abstract void draw(Graphics2D g, int camX, int camY);
    //draw = metodo obrigatorio para as subClasses desenharem

    //camX e camY serve para mover a camera movem o mundo sem mover o jogador

    // Graphics2D g é a caneta usada para desenhar, e que vem do metodo PaintComponent() do painel.

    //---- é literalmente a caneta usada para desenhar coisas na tela.-------//

    //---------e o metodo draw() recebe a caneta e literalmente pede pra desenhar---------//

    //EX: "Desenhe o jogador aqui, com essas cores, nesses pixels".



}
