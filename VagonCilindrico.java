public class VagonCilindrico extends Vagon {
    private int radio;
    private int largo;

    public VagonCilindrico(int radio, int largo) {
        this.radio = radio;
        this.largo = largo;
    }

    @Override
    public double calcularVolumen() {
        return Math.PI * radio * radio * largo;
    }

    // Getters y setters
    public int getRadio() { return radio; }
    public void setRadio(int radio) { this.radio = radio; }

    public int getLargo() { return largo; }
    public void setLargo(int largo) { this.largo = largo; }
}
