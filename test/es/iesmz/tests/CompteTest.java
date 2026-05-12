package es.iesmz.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompteTest {

    private Compte compte;

    @BeforeEach
    void setUp() {
        compte = new Compte("1234567890", "Test Titular");
    }

    @Test
    void testCompruebaIBAN1() {
        assertTrue(compte.compruebaIBAN("ES6621000418401234567891"));
    }

    @Test
    void testCompruebaIBAN2() {
        assertTrue(compte.compruebaIBAN("ES6000491500051234567892"));
    }

    @Test
    void testCompruebaIBAN3() {
        assertTrue(compte.compruebaIBAN("ES9420805801101234567891"));
    }

    @Test
    void testCompruebaIBAN4() {
        assertFalse(compte.compruebaIBAN("ES7600246912501234567891"));
    }

    @Test
    void testCompruebaIBAN5() {
        assertFalse(compte.compruebaIBAN("ES4721000418401234567891"));
    }

    @Test
    void testCompruebaIBAN6() {
        assertFalse(compte.compruebaIBAN("ES8200491500051234567892"));
    }

    @Test
    void testGeneraIBAN1() {
        assertEquals("ES7100302053091234567895", compte.generaIBAN("0030", "2053", "09", "1234567895"));
    }

    @Test
    void testGeneraIBAN2() {
        assertEquals("ES1000492352082414205416", compte.generaIBAN("0049", "2352", "08", "2414205416"));
    }

    @Test
    void testGeneraIBAN3() {
        assertEquals("ES1720852066623456789011", compte.generaIBAN("2085", "2066", "62", "3456789011"));
    }

    @Test
    void testGeneraIBAN4() {
        assertNull(compte.generaIBAN("2085", "2066", "62", "3456AE9011"));
    }

    @Test
    void testGeneraIBAN5() {
        assertNull(compte.generaIBAN("208", "2066", "62", "3456789011"));
    }

    @Test
    void testGeneraIBAN6() {
        assertNull(compte.generaIBAN("2080", "20A6", "62", "3456789011"));
    }

    @Test
    void testGeneraIBAN7() {
        assertNull(compte.generaIBAN("2080", "2086", "6", "3456789011"));
    }

    @Test
    void testGeneraIBAN8() {
        assertNull(compte.generaIBAN("2080", "2086", "63", "345678911"));
    }
}