package formas;

public class Circulo extends Forma implements Exibivel {

    private double raio;

    public Circulo(double raio) {
        super("Circulo");
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public void exibir() {
        System.out.println(toString());
        System.out.println("-------------");
    }
}