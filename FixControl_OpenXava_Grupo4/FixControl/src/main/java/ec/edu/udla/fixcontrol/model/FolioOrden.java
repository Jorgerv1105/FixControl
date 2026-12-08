package ec.edu.udla.fixcontrol.model;

import org.openxava.calculators.ICalculator;

public class FolioOrden implements ICalculator {
    public Object calculate() { return "OT-" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 21).toUpperCase(java.util.Locale.ROOT); }
}
