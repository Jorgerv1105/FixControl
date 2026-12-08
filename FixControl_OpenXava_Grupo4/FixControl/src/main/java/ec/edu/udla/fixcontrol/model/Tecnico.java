package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Entity
@Table(name = "tecnico")
@View(members = "idTecnico; nombre; especialidad, activo; ordenes")
@Tab(properties = "idTecnico, nombre, especialidad, activo")
public class Tecnico {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id_tecnico")
    private Long idTecnico;

    @Required @NotBlank @Size(min = 2, max = 120) @Column(name = "nombre", length = 120, nullable = false)
    private String nombre;

    @Column(name = "especialidad", length = 120)
    private String especialidad;

    @DefaultValueCalculator(org.openxava.calculators.TrueCalculator.class) @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "tecnico") @ReadOnly @ListProperties("folio, ingreso, estado")
    private Collection<OrdenReparacion> ordenes = new ArrayList<>();

    public Long getIdTecnico() { return idTecnico; }
    public void setIdTecnico(Long value) { idTecnico = value; }

    public String getNombre() { return nombre; }
    public void setNombre(String value) { nombre = value; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String value) { especialidad = value; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean value) { activo = value; }

    public Collection<OrdenReparacion> getOrdenes() { return ordenes; }
    public void setOrdenes(Collection<OrdenReparacion> value) { ordenes = value; }

}
