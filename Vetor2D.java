public class Vetor2D {
    // Classe para as posições 2D
    // Atributos
    public double x = 0.0;
    public double y = 0.0;

    // Construtor
    public Vetor2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Eu coloquei polimorfismo da classe objeto para poder printar futuramente a posição, talvez pra debug ou sla
    @Override
    public String toString() {
        return "Vetor2D(" + x + ", " + y + ");";
    }
}
