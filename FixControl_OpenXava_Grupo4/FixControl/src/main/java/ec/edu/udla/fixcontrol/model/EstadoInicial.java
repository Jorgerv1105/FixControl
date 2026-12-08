package ec.edu.udla.fixcontrol.model;

import org.openxava.calculators.ICalculator;

public class EstadoInicial implements ICalculator {
    public Object calculate() { return EstadoOrden.PENDIENTE; }
}
