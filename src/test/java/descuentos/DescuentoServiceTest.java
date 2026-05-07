package descuentos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DescuentoServiceTest {

    private DescuentoService service;

    @BeforeEach
    void setUp() {
        service = new DescuentoService();
    }

    @Test
    @DisplayName("Cliente premium con compra grande obtiene 25% de descuento")
    void premiumCompraGrande() {

        Cliente cliente = new Cliente("Ana", true);

        double total = service.calcularDescuento(10000, cliente);

        assertEquals(7500, total);
    }

    @Test
    @DisplayName("Cliente premium con compra pequeña obtiene 15% de descuento")
    void premiumCompraPequena() {

        Cliente cliente = new Cliente("Luis", true);

        double total = service.calcularDescuento(5000, cliente);

        assertEquals(4250, total);
    }

    @Test
    @DisplayName("Cliente normal con compra grande obtiene 10% de descuento")
    void normalCompraGrande() {

        Cliente cliente = new Cliente("Carlos", false);

        double total = service.calcularDescuento(10000, cliente);

        assertEquals(9000, total);
    }

    @Test
    @DisplayName("Cliente normal con compra pequeña no obtiene descuento")
    void normalCompraPequena() {

        Cliente cliente = new Cliente("Maria", false);

        double total = service.calcularDescuento(5000, cliente);

        assertEquals(5000, total);
    }

    @Test
    @DisplayName("Debe lanzar excepción si el monto es negativo")
    void montoNegativo() {

        Cliente cliente = new Cliente("Pedro", false);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularDescuento(-100, cliente)
        );
    }
}
