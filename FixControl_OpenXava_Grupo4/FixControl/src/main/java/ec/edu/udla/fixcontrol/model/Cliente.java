package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Entity
@Table(name = "cliente")
@View(members = "codigoCliente; nombre; telefono, correo; activo; dispositivos")
@Tab(properties = "codigoCliente, nombre, telefono, correo, activo")
public class Cliente {

    @Id @Column(name = "codigo_cliente", length = 20, updatable = false) @DefaultValueCalculator(CodigoCliente.class) @ReadOnly
    private String codigoCliente;

    @Required @NotBlank @Size(min = 2, max = 120) @Column(name = "nombre", length = 120, nullable = false)
    private String nombre;

    @Required @Pattern(regexp = "(?=(?:[^0-9]*[0-9]){7})[+0-9() -]{7,20}", message = "El teléfono requiere al menos siete dígitos.") @Column(length = 20, nullable = false)
    private String telefono;

    @Email @Column(length = 120)
    private String correo;

    @DefaultValueCalculator(org.openxava.calculators.TrueCalculator.class) @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "cliente") @ReadOnly @ListProperties("codigoEquipo, marca, modelo")
    private Collection<Dispositivo> dispositivos = new ArrayList<>();

    public String getCodigoCliente() { return codigoCliente; }
    public void setCodigoCliente(String value) { codigoCliente = value; }

    public String getNombre() { return nombre; }
    public void setNombre(String value) { nombre = value; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String value) { telefono = value; }

    public String getCorreo() { return correo; }
    public void setCorreo(String value) { correo = value; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean value) { activo = value; }

    public Collection<Dispositivo> getDispositivos() { return dispositivos; }
    public void setDispositivos(Collection<Dispositivo> value) { dispositivos = value; }

}
