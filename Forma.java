public class Forma {
    // Classe abstrata para fazer a herança das outras formas
    // Atributos
    private double   _area      = 0.0;
    private double   _perimetro = 0.0;
    private String   _cor       = "";
    private Vetor2D  _posicao   = new Vetor2D(0.0, 0.0);
    public int id;

    // Construtor
    public Forma(String cor, Vetor2D posicao) {
        this._cor       = cor;
        this._posicao   = posicao;
    }

    // Getters e setters
    // Area
    public double get_area() {
            return _area;
        }

    public void set_area(double _area) {
        this._area = _area;
    }

    // Perimetro
    public double get_perimetro() {
        return _perimetro;
    }

    public void set_perimetro(double _perimetro) {
        this._perimetro = _perimetro;
    }

    // Métodos

    protected void calcular_atributos(double[] info /* Vamos passar a informação por array, pra não ter problemas com formas que precisam de mais variáveis para os calculos */) {
        // sera feito o polimorfismo nas classes filhas, assim a gente bate a meta do professor rs
    }

    public String get_dados(String dados_adicionais) {
        return dados_adicionais + "\nÁrea: " + _area + "m²\nPerímetro: " + _perimetro + "m\nCor: " + _cor + "\nPosição: " + _posicao.toString() + "\n------------------------------";
    }

}
