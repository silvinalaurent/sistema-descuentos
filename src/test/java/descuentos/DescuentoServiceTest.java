package descuentos;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Tests del servicio de descuentos")
public class DescuentoServiceTest {

    private DescuentoService service;

    @BeforeEach
    void setUp() {
        service = new DescuentoService();
        System.out.println("=== Iniciando test ===");
    }

    @AfterEach
    void tearDown() {
        System.out.println("=== Finalizando test ===");
    }

    @Test
    @DisplayName("Premium + compra >= 10000 => 25% descuento")
    void premiumCompraGrande() {

        Cliente cliente = new Cliente("Ana", true);
        double monto = 10000;

        double resultado = service.calcularDescuento(monto, cliente);

        assertAll("Validaciones premium compra grande",
                () -> assertEquals(7500, resultado,
                        "El total debería tener un 25% de descuento"),
                () -> assertTrue(resultado < monto,
                        "El resultado debería ser menor al monto original")
        );
    }

    @Test
    @DisplayName("Premium + compra < 10000 => 15% descuento")
    void premiumCompraPequena() {

        Cliente cliente = new Cliente("Luis", true);
        double monto = 5000;

        double resultado = service.calcularDescuento(monto, cliente);

        assertAll("Validaciones premium compra pequeña",
                () -> assertEquals(4250, resultado,
                        "El total debería tener un 15% de descuento"),
                () -> assertNotEquals(monto, resultado,
                        "El monto debería modificarse")
        );
    }

    @Test
    @DisplayName("Cliente normal + compra >= 10000 => 10% descuento")
    void normalCompraGrande() {

        Cliente cliente = new Cliente("Carlos", false);
        double monto = 10000;

        double resultado = service.calcularDescuento(monto, cliente);

        assertAll("Validaciones cliente normal compra grande",
                () -> assertEquals(9000, resultado,
                        "El total debería tener un 10% de descuento"),
                () -> assertTrue(resultado > 0,
                        "El resultado debe ser positivo")
        );
    }

    @Test
    @DisplayName("Cliente normal + compra < 10000 => sin descuento")
    void normalCompraPequena() {

        Cliente cliente = new Cliente("Maria", false);
        double monto = 5000;

        double resultado = service.calcularDescuento(monto, cliente);

        assertEquals(monto, resultado,
                "El cliente normal no debería recibir descuento");
    }

    @Test
    @DisplayName("Debe lanzar IllegalArgumentException si monto es negativo")
    void montoNegativo() {

        Cliente cliente = new Cliente("Pedro", false);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularDescuento(-100, cliente),
                "Se esperaba una excepción por monto negativo"
        );

        assertEquals(
                "El monto no puede ser negativo",
                exception.getMessage(),
                "El mensaje de error no coincide"
        );
    }

    @Test
    @DisplayName("Caso borde: monto exactamente 10000")
    void montoExacto10000() {

        Cliente cliente = new Cliente("Laura", false);

        double resultado = service.calcularDescuento(10000, cliente);

        assertEquals(9000, resultado,
                "El monto 10000 debe incluir descuento");
    }

    @Test
    @DisplayName("Caso borde: monto igual a cero")
    void montoCero() {

        Cliente cliente = new Cliente("Jorge", true);

        double resultado = service.calcularDescuento(0, cliente);

        assertEquals(0, resultado,
                "El monto cero debe devolver cero");
    }
}