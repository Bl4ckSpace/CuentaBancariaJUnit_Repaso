import org.junit.jupiter.api.Test;
import com.ejercicio.CuentaBancaria;

import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {

    @Test
    public void crearCuenta() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertEquals("Manolo", cuentaBancaria.getTitular(), "No es el mismo titular.");
        assertEquals(10000, cuentaBancaria.getSaldo(), "No es el mismo saldo.");
    }

    @Test
    public void cuentaSinTitular() {
        assertThrows(IllegalArgumentException.class, ()->new CuentaBancaria("", 10000));
    }

    @Test
    public void cuentaConSaldoNegativo() {
        assertThrows(IllegalArgumentException.class, ()->new CuentaBancaria("Manolo", -10000));
    }

    @Test
    void depositarTest() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        cuentaBancaria.depositar(1000);
        assertEquals(11000, cuentaBancaria.getSaldo(), "No se depositó nada al ser 0 o menos.");
    }

    @Test
    void depositarTestNegativo() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertThrows(IllegalArgumentException.class, ()->cuentaBancaria.depositar(-1000));
    }

    @Test
    void depositarTest0() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertThrows(IllegalArgumentException.class, ()->cuentaBancaria.depositar(0));
    }

    @Test
    void retirarTest() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        cuentaBancaria.retirar(1000);
        assertEquals(9000, cuentaBancaria.getSaldo(), "No se retiró nada al ser 0 o menos.");
    }

    @Test
    void retirarTestNegativo() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertThrows(IllegalArgumentException.class, ()->cuentaBancaria.depositar(-1000));
    }

    @Test
    void retirarTest0() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertThrows(IllegalArgumentException.class, ()->cuentaBancaria.depositar(0));
    }

    @Test
    void retirarTestSaldoInvalido() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertThrows(IllegalStateException.class, ()->cuentaBancaria.retirar(11000));
    }

    @Test
    void transferirTest() {
        CuentaBancaria cuentaBancaria1 = new CuentaBancaria("Manolo", 10000);
        CuentaBancaria cuentaBancaria2 = new CuentaBancaria("Juan", 15000);
        cuentaBancaria1.transferir(cuentaBancaria2,1000);
        assertEquals(9000, cuentaBancaria1.getSaldo(), "No se transfirió nada al ser 0 o menos.");
        assertEquals(16000, cuentaBancaria2.getSaldo(), "No se transfirió nada al ser 0 o menos.");
    }

    @Test
    void transferirTestSinDestino() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 10000);
        assertThrows(IllegalArgumentException.class, ()->cuentaBancaria.transferir(null, 1000));
    }

    @Test
    void transferirTestSaldoInsuficiente() {
        CuentaBancaria cuentaBancaria = new CuentaBancaria("Manolo", 0);
        assertThrows(IllegalStateException.class, ()->cuentaBancaria.transferir(new CuentaBancaria("Juan", 15000), 1000));
    }
}