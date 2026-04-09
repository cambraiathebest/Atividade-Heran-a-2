package formas;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Forma> formas = new ArrayList<>();

        formas.add(new Circulo(5));
        formas.add(new Retangulo(4, 6));
        formas.add(new Triangulo(3, 4, 5));

        for (Forma f : formas) {
            ((Exibivel) f).exibir();
        }
    }
}