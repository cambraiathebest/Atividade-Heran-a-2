package formas;

public class Triangulo extends Forma implements Exibivel {

    private double a;
    private double b;
    private double c;

    public Triangulo(double a, double b, double c) {
        super("Triangulo");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double calcularArea() {
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double calcularPerimetro() {
        return a + b + c;
    }

    @Override
    public void exibir() {
        System.out.println(toString());
        System.out.println("-------------");
    }
}