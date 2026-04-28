public class VagonCubico extends Vagon {
    private int alto;
    private int ancho;
    private int profundidad;

    public VagonCubico(int alto, int ancho, int profundidad) {
        this.alto = alto;
        this.ancho = ancho;
        this.profundidad = profundidad;
    }

    @Override
    public double calcularVolumen() {
        return (double) alto * ancho * profundidad;
    }

    // Getters y setters
    public int getAlto() { return alto; }
    public void setAlto(int alto) { this.alto = alto; }

    public int getAncho() { return ancho; }
    public void setAncho(int ancho) { this.ancho = ancho; }

    public int getProfundidad() { return profundidad; }
    public void setProfundidad(int profundidad) { this.profundidad = profundidad; }
}
