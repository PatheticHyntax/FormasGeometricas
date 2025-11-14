public class Quadrado extends Forma {
    // Classe do quadrado
    // Atributos
    private double _lado;
    
    // Constante que diz que forma é
    public final String tipo = "Quadrado";

    public Quadrado(double lado, String cor, Vetor2D posicao) {
        super(cor, posicao);
        this._lado = lado;
        calcular_atributos(new double[] { this._lado });
    }

    @Override
    protected void calcular_atributos(double[] info) {
        // Formula da area do quadrado: lado x lado | L x L
        set_area(info[0] * info[0]);
        // Formula do perimetro do quadrado: lado x 4 | 4L
        set_perimetro(info[0] * 4);
    }

    @Override
    public String toString() {
        String dados_adicionais = "Dados do " + tipo + " de ID '" + id + "':\nLado: " + _lado + "m";
        return super.get_dados(dados_adicionais);
    }
}
