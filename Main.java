public class Main {
    public static void main(String[] args) {
        Vagon vagonCubico = new VagonCubico(5, 3, 4);
        Vagon vagonCilindrico = new VagonCilindrico(2, 10);

        System.out.println("Volumen VagonCubico (5x3x4): " + vagonCubico.calcularVolumen());
        System.out.println("Volumen VagonCilindrico (radio=2, largo=10): " + vagonCilindrico.calcularVolumen());
    }
}
