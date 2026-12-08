package ec.edu.udla.fixcontrol.model;

import org.openxava.calculators.ICalculator;

public class CodigoCliente implements ICalculator {
    public Object calculate() { return "CL-" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 17).toUpperCase(java.util.Locale.ROOT); }
}
