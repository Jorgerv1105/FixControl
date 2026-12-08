package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Embeddable
@View(members = "costoUsd, entrega")
public class Estimacion {

    @Required @NotNull @DecimalMin("0.00") @DecimalMax("999999.99") @Digits(integer = 6, fraction = 2) @Column(name = "costo_usd", precision = 8, scale = 2, nullable = false)
    private BigDecimal costoUsd;

    @Required @NotNull @Column(nullable = false)
    private LocalDate entrega;

    public BigDecimal getCostoUsd() { return costoUsd; }
    public void setCostoUsd(BigDecimal value) { costoUsd = value; }

    public LocalDate getEntrega() { return entrega; }
    public void setEntrega(LocalDate value) { entrega = value; }

}
