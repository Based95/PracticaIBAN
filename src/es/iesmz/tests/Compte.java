package es.iesmz.tests;

import java.math.BigInteger;

public class Compte {
    private String numeroCuenta;
    private String titular;

    public Compte(String numeroCuenta, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
    }

    public boolean compruebaIBAN(String iban) {
        if (iban == null || iban.length() != 24 || !iban.startsWith("ES")) {
            return false;
        }

        String controlStr = iban.substring(2, 4);
        String ccc = iban.substring(4);

        if (!controlStr.matches("\\d+") || !ccc.matches("\\d+")) {
            return false;
        }

        String numeroParaCalcular = ccc + "142800";

        BigInteger granNumero = new BigInteger(numeroParaCalcular);
        BigInteger divisor = new BigInteger("97");
        int resto = granNumero.remainder(divisor).intValue();

        int digitoControlCalculado = 98 - resto;

        String digitoControlFormateado = String.format("%02d", digitoControlCalculado);

        return controlStr.equals(digitoControlFormateado);
    }

    public String generaIBAN(String entitat, String oficina, String dc, String compte) {
        if (entitat == null || entitat.length() != 4 || !entitat.matches("\\d+")) return null;
        if (oficina == null || oficina.length() != 4 || !oficina.matches("\\d+")) return null;
        if (dc == null || dc.length() != 2 || !dc.matches("\\d+")) return null;
        if (compte == null || compte.length() != 10 || !compte.matches("\\d+")) return null;

        String ccc = entitat + oficina + dc + compte;
        String numeroParaCalcular = ccc + "142800";

        BigInteger granNumero = new BigInteger(numeroParaCalcular);
        BigInteger divisor = new BigInteger("97");
        int resto = granNumero.remainder(divisor).intValue();

        int digitoControlCalculado = 98 - resto;
        String digitoControlFormateado = String.format("%02d", digitoControlCalculado);

        return "ES" + digitoControlFormateado + ccc;
    }
}