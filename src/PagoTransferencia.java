public class PagoTransferencia implements MetodoPago,Verificable{
    private String numCuenta;
    private String banco;
    private String titular;

    public PagoTransferencia(String numCuenta, String banco, String titular){
        this.numCuenta = numCuenta;
        this.banco = banco;
        this.titular = titular;
    }
    @Override
    public boolean validar(){
        if(numCuenta.length()==10){
            System.out.println("✔Validacion exitosa");
            return true;
        }
        System.out.println("✖Numero de cuenta invalido");
        return false;
    }
    @Override
    public boolean procesarPago(double monto, String referencia){
        System.out.println("Pago procesado: $"+monto+" -Referencia: "+referencia);
        return true;
    }
    @Override
    public String generarComprobante(){
        return "TRANSF-"+numCuenta+"-TXN";
    }
    @Override
    public boolean verificarIdentidad(String documento){
        System.out.println("✔Identidad verificada: CI"+documento);
        return true;
    }
    @Override
    public boolean esSeguro(){
        System.out.println("✔Metodo de pago seguro");
        return true;
    }
}
