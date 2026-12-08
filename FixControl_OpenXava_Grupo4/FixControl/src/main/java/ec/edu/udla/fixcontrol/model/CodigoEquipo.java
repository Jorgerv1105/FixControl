package ec.edu.udla.fixcontrol.model;

import org.openxava.calculators.ICalculator;

public class CodigoEquipo implements ICalculator {
    public Object calculate() { return "EQ-" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 17).toUpperCase(java.util.Locale.ROOT); }
}
