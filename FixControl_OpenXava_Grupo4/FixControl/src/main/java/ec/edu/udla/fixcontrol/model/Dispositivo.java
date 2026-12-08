package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Entity
@Table(name = "dispositivo")
@View(members = "codigoEquipo; cliente; marca, modelo; serieImei, activo; ordenes")
@Tab(properties = "codigoEquipo, cliente.nombre, marca, modelo, serieImei, activo")
public class Dispositivo {

    @Id @Column(name = "codigo_equipo", length = 20, updatable = false) @DefaultValueCalculator(CodigoEquipo.class) @ReadOnly
    private String codigoEquipo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "codigo_cliente", nullable = false) @Required @DescriptionsList(descriptionProperties = "codigoCliente, nombre")
    private Cliente cliente;

    @Required @NotBlank @Size(min = 2, max = 60) @Column(name = "marca", length = 60, nullable = false)
    private String marca;

    @Required @NotBlank @Size(min = 2, max = 60) @Column(name = "modelo", length = 60, nullable = false)
    private String modelo;

    @Pattern(regexp = "[A-Za-z0-9-]{5,50}") @Column(name = "serie_imei", unique = true, length = 50)
    private String serieImei;

    @DefaultValueCalculator(org.openxava.calculators.TrueCalculator.class) @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "dispositivo") @ReadOnly @ListProperties("folio, ingreso, estado")
    private Collection<OrdenReparacion> ordenes = new ArrayList<>();

    public String getCodigoEquipo() { return codigoEquipo; }
    public void setCodigoEquipo(String value) { codigoEquipo = value; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente value) { cliente = value; }

    public String getMarca() { return marca; }
    public void setMarca(String value) { marca = value; }

    public String getModelo() { return modelo; }
    public void setModelo(String value) { modelo = value; }

    public String getSerieImei() { return serieImei; }
    public void setSerieImei(String value) { serieImei = value == null || value.isBlank() ? null : value.trim().toUpperCase(Locale.ROOT); }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean value) { activo = value; }

    public Collection<OrdenReparacion> getOrdenes() { return ordenes; }
    public void setOrdenes(Collection<OrdenReparacion> value) { ordenes = value; }

}
