/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Model.Cliente;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class ArqueoCaja {
    private final Map<Cliente, BigDecimal> pagosPorCliente = new HashMap<>();
    private final Map<String, BigDecimal> pagosPorMetodo = new HashMap<>();

    public ArqueoCaja(LocalDate fecha) {
    }

    public void registrarPago(Cliente cliente, BigDecimal monto, String metodo) {
        pagosPorCliente.merge(cliente, monto, BigDecimal::add);
        pagosPorMetodo.merge(metodo, monto, BigDecimal::add);
    }

    public BigDecimal totalDelDia() {
        return pagosPorMetodo.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<Cliente, BigDecimal> getPagosPorCliente() { return pagosPorCliente; }
    public Map<String, BigDecimal> getPagosPorMetodo() { return pagosPorMetodo; }
}
