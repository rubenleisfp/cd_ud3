package com.parking;

public class GestorSalidas {

    private PasarelaPago pasarela;
    private ServicioSms sms;

    public GestorSalidas(PasarelaPago pasarela, ServicioSms sms) {
        this.pasarela = pasarela;
        this.sms = sms;
    }

    public boolean cobrarSalida(String matricula, int minutos, String telefono) {
        double importe = Tarifa.calcular(minutos);
        if (importe == 0.0) {
            return true;
        }
        boolean pagado = false;
        int intentos = 0;
        while (!pagado && intentos < 3) {
            pagado = pasarela.cobrar(matricula, importe);
            intentos = intentos + 1;
        }
        if (!pagado) {
            return false;
        }
        try {
            sms.enviar(telefono, "Pago de " + importe + " euros recibido. Gracias.");
        } catch (IllegalStateException e) {
            // el SMS es secundario
        }
        return true;
    }
}