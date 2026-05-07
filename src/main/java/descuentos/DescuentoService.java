package descuentos;

public class DescuentoService {

    public double calcularDescuento(double monto, Cliente cliente) {

        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }

        if (cliente.isPremium()) {

            if (monto >= 10000) {
                return monto * 0.75;
            }

            return monto * 0.85;
        }

        if (monto >= 10000) {
            return monto * 0.90;
        }

        return monto;
    }
}
