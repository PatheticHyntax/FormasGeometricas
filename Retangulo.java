public class Retangulo extends Forma {
    // Classe do quadrado
    // Atributos
    private double _largura, _altura;
    // Constante que diz que forma é
    public final String tipo = "Retângulo";

    public Retangulo(double largura, double altura, String cor, Vetor2D posicao) {
        super(cor, posicao);
        this._largura = largura;
        this._altura = altura;

        calcular_atributos(new double[] { this._largura, this._altura });
    }

    @Override
    protected void calcular_atributos(double[] info) {
        // Formula da area do retangulo: largura x altura | w x h
        set_area(info[0] * info[1]);
        // Formula do perimetro do retangulo: largura x 2 + altura x 2 | 2w + 2h
        set_perimetro((info[0] * 2) + (info[1] * 2));
    }

    @Override
    public String toString() {
        String dados_adicionais = "Dados do " + tipo + " de ID '" + id + "':\nLargura: " + _largura + "m\nAltura: " + _altura + "m";
        return super.get_dados(dados_adicionais);
    }
}
