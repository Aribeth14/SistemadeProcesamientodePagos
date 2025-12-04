public interface Reembolsable {
    boolean procesarDevolucion(double monto, String montivo);
    int diasParaDevolucion();
}
