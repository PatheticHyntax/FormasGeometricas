public class Triangulo extends Forma{
    // Classe do quadrado
    // Atributos
    private double _base, _altura;
    
    // Constante que diz que forma é
    public final String tipo = "Triângulo";

    public Triangulo(double base, double altura, String cor, Vetor2D posicao) {
        super(cor, posicao);
        this._base = base;
        this._altura = altura;
        calcular_atributos(new double[] { this._base, this._altura });
    }

    @Override
    protected void calcular_atributos(double[] info) {
        // Formula da area do triangulo: base x altura / 2 | b x h / 2
        set_area((info[0] * info[1])/2);
        // Formula do perimetro do triângulo: lado x 4 | 4L
        set_perimetro(Math.sqrt((info[0] * info[0]) + (info[1] * info[1])));
    }

    @Override
    public String toString() {
        String dados_adicionais = "Dados do " + tipo + " de ID '" + id + "':\nBase: " + _base + "m" + "\nAltura: " + _altura + "m";
        return super.get_dados(dados_adicionais);
    }
}
