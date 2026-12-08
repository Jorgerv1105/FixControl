package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Entity
@Table(name = "cuenta_usuario")
@View(members = "idCuenta; usuario, rol; tecnico; activa, cambioObligatorio")
@Tab(properties = "idCuenta, usuario, rol, tecnico.nombre, activa")
public class CuentaUsuario {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id_cuenta")
    private Long idCuenta;

    @Required @NotBlank @Size(min = 4, max = 60) @Column(nullable = false, unique = true, length = 60)
    private String usuario;

    @Required @Enumerated(EnumType.STRING) @Column(nullable = false, length = 16)
    private Rol rol;

    @OneToOne(fetch = FetchType.LAZY, optional = true) @JoinColumn(name = "id_tecnico", unique = true) @DescriptionsList(descriptionProperties = "nombre")
    private Tecnico tecnico;

    @DefaultValueCalculator(org.openxava.calculators.TrueCalculator.class) @Column(nullable = false)
    private boolean activa = true;

    @Hidden @Column(name = "hash_clave", length = 255, nullable = false)
    private String hashClave;

    @DefaultValueCalculator(org.openxava.calculators.TrueCalculator.class) @Column(name = "cambio_obligatorio", nullable = false)
    private boolean cambioObligatorio = true;

    @Hidden @Column(name = "fallos_recientes", nullable = false)
    private String fallosRecientes = "[]";

    @Hidden @Column(name = "bloqueada_hasta")
    private LocalDateTime bloqueadaHasta;

    public Long getIdCuenta() { return idCuenta; }
    public void setIdCuenta(Long value) { idCuenta = value; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String value) { usuario = value; }

    public Rol getRol() { return rol; }
    public void setRol(Rol value) { rol = value; }

    public Tecnico getTecnico() { return tecnico; }
    public void setTecnico(Tecnico value) { tecnico = value; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean value) { activa = value; }

    public String getHashClave() { return hashClave; }
    public void setHashClave(String value) { hashClave = value; }

    public boolean isCambioObligatorio() { return cambioObligatorio; }
    public void setCambioObligatorio(boolean value) { cambioObligatorio = value; }

    public String getFallosRecientes() { return fallosRecientes; }
    public void setFallosRecientes(String value) { fallosRecientes = value; }

    public LocalDateTime getBloqueadaHasta() { return bloqueadaHasta; }
    public void setBloqueadaHasta(LocalDateTime value) { bloqueadaHasta = value; }

    @AssertTrue(message = "El perfil técnico exige un técnico asociado. Los demás perfiles deben dejar el vínculo vacío.")
    private boolean isVinculoValido() { return (rol == Rol.TECNICO) == (tecnico != null); }

    // Marcador inusable hasta que el servicio de credenciales aprovisione la cuenta.
    @PrePersist
    private void inicializarCredencial() { if (hashClave == null) hashClave = "!"; }

}
