import  java.time.LocalDate;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double totalProcesado=0;
        double totalDevuelto=0;
        System.out.println("===PROCESAMIENTO DE PAGOS===");
        //Pago con tarjeta
        System.out.println("---Pago con Tarjeta de ---");
        PagoTarjeta tarj=new PagoTarjeta("123456785678","123",LocalDate.of(2030,5,1),"Juan Perez");
        if(tarj.validar()){
            tarj.verificarIdentidad("1234567890");
            tarj.esSeguro();
            tarj.procesarPago(250,"TXN-001");
            System.out.println("Comprobante: Tarjeta-xxx-5678-TXN-001");
            totalProcesado+=250;
        }
        //Pago con PAYPAL
        System.out.println("---Pago con PayPal---");
        PagoPayPal paypal=new PagoPayPal("usuario@email.com","TOKEN123");
        if(paypal.validar()){
            paypal.procesarPago(180,"TXN-002");
            System.out.println("Comprobante: PayPal-usuario@email.com-TXN-002");
            totalProcesado+=180;
        }
        //Pago Transferencia
        System.out.println("---Pago con Transferencia---");
        PagoTransferencia transf=new PagoTransferencia("1234567890","Pichincha","Luis Gomez");
        if(transf.validar()){
            transf.verificarIdentidad("0987654321");
            transf.esSeguro();
            transf.procesarPago(500,"TXN-003");
            System.out.println("Comprobante: TRANSFER-1234567890-TXN-003");
            totalProcesado+=500;
        }

        System.out.println("===PROCESAMIENTO DE DEVOLUCIONES===");
        //Devolucion tarjeta
        System.out.println("---Devolucion Tarjeta---");
        tarj.procesarDevolucion(50,"Producto defectuoso");
        System.out.println("Dias pemitidos: "+tarj.diasParaDevolucion()+" dias");
        totalDevuelto+=50;
        //Devolucion transferencia
        System.out.println("---Devolucion Transferencia---");
        System.out.println("✖ Este metodo de pago no permite devoluciones ");

        //Totales
        System.out.println("Total Procesado: $"+totalProcesado);
        System.out.println("Total Devuelto: $"+totalDevuelto);
        System.out.println("Neto: $"+(totalProcesado-totalDevuelto));
    }
}
