import java.awt.*;

public class Jogador extends Entidade { // jogador = personagem controlado pelo usuário , herdando tudo da classe entidade
    //EX: "passos, tamanho, velocidade, posição etc..
    private int id;         // ID do jogador no banco
    private String name; // Nome do jogador
    private int hp; // Vida do jogador
    private int steps;//Quantidade de passos dados
    private int size;
    private int speed;
    // Construtor completo > usado quando voce ja tem todos os dados do banco de dados
    public Jogador(int id, int steps, String name, int hp, double x, double y, int size, double speed) {
        super(x, y, size, speed, steps);
        this.id = id;
        this.name = name;
        this.hp = hp;
        this.steps = steps;
        this.size = size;



    }

    // Construtor sem ID (para novos jogadores) > quando o jogador ainda nao existe no banco
    public Jogador(String name, int steps, int hp, double x, double y, int size, double speed) {
        super(x, y, size, speed,steps);
        this.name = name;
        this.hp = hp;

    }

    // Construtor com inteiros para facilitar criação
    public Jogador(String name, int hp, int steps, int x, int y, int size) {
        super((double)x, (double)y, size, 5.0,steps); // velocidade padrão padrão
        //converte x e y para double
        this.name = name;
        this.hp = hp;
        this.steps = steps;
    }

    // Construtor simples -> cria um jogador padrão generico
    public Jogador(double x, double y, int size, double speed,int steps){
        super(x, y, size, speed,steps);
        this.name = "Player";
        this.hp = 100;
        this.steps = 0;
    }

    // ---------- GETTERS ---------- // -> serve pra acessar e alterar dados do jogador com segurança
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

    // ---------- SETTERS ---------- // -> serve pra acessar e alterar dados do jogador com segurança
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

    // Incrementa os passos -> cada vez que o jogador anda voce chama os passos somando p +1 no contador de passos
    public void incrementSteps() {
        this.steps++;
    }

    // ---------- DESENHO ---------- // -> obrigatorio por causa da classe Entidade
    //----------- converte posição do jogador -> posição da tela com a camera ------//
    @Override
    public void draw(Graphics2D g, int camX, int camY) {
        int drawX = (int) getX() - camX;
        int drawY = (int) getY() - camY;

        g.setColor(new Color(204, 34, 34)); //determina a cor do personagem
        g.fillOval(drawX, drawY, getSize(), getSize());
    }
    private int pontos;
    public void addPontos(int p) {pontos += p;}
    public int getPontos(){return pontos;}

}


