import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        System.out.println("---------- PROGRAMA DE FORMAS GEOMÉTRICAS - POO ----------");
        ArrayList<Forma> formas = new ArrayList<>();
        for (int i = 0; i < formas.size(); i++) {
            switch (i) {
                case 0:
                    formas.add(new Quadrado(2, "Azul", new Vetor2D(10, 20)));
                    break;
                case 1:
                    formas.add(new Retangulo(2, 8, "Vermelho", new Vetor2D(-10, 2)));
                    break;
                case 2:
                    formas.add(new Triangulo(3, 4, "Amarelo", new Vetor2D(30, -10.5)));
                

            } 
            formas.get(i).id = i;
            System.out.println(formas.get(i).toString());
        }
    }
}