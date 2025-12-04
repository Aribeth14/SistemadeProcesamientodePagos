import java.time.LocalDate;
public class PagoTarjeta implements MetodoPago,Reembolsable,Verificable {
    private String numTarjeta;
    private String cvv;
    private LocalDate fechaExpiracion;
    private String titular;

    public PagoTarjeta(String numTarjeta, String cvv, LocalDate fechaExpiracion, String titular) {
        this.numTarjeta = numTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
    }
    @Override
    public boolean validar(){
        if(cvv.length() ==3 && fechaExpiracion.isAfter(LocalDate.now()) ){
            System.out.println("✔Validacion exitosa");
            return true;
        }
        System.out.println("✖Error en validacion de tarjeta");
        return false;
    }
    @Override
    public boolean procesarPago(double monto, String referencia){
        System.out.println("Pago procesado: $"+monto+" -Referencia: "+referencia);
        return true;
    }
    @Override
    public String generarComprobante(){
        String ultimos4=numTarjeta.substring(numTarjeta.length()-4);
        return  "TARJETA -XXXX-"+ultimos4+"-TXN";
    }
    @Override
    public boolean procesarDevolucion(double monto, String montivo) {
        System.out.println("✔Devolucion procesada:$ "+monto);
        System.out.println("Motivo: "+montivo);
        return true;
    }
    @Override
    public int diasParaDevolucion() {
        return 30;
    }
    @Override
    public boolean verificarIdentidad(String documento) {
        System.out.println("✔ Identidad verificada: CI "+documento);
        return true;
    }
    @Override
    public boolean esSeguro() {
        System.out.println("✔Metodo de paga seguro");
        return true;
    }
}
