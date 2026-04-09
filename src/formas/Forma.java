package formas;

public abstract class Forma {

    private String tipo;

    public Forma(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    @Override
    public String toString() {
        return "Forma: " + tipo
                + "\nÁrea: " + calcularArea()
                + "\nPerímetro: " + calcularPerimetro();
    }
}