package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Entity
@Table(name = "evento_auditoria")
@View(members = "idEvento, tipo; instante; autor; orden; cuentaObjeto; valorAnterior; valorNuevo; motivo")
@Tab(properties = "idEvento, tipo, instante, autor.usuario, orden.folio, cuentaObjeto.usuario")
public class EventoAuditoria {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id_evento")
    private Long idEvento;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "id_autor", nullable = false) @Required @DescriptionsList(descriptionProperties = "usuario")
    private CuentaUsuario autor;

    @ManyToOne(fetch = FetchType.LAZY, optional = true) @JoinColumn(name = "folio_orden") @DescriptionsList(descriptionProperties = "folio")
    private OrdenReparacion orden;

    @ManyToOne(fetch = FetchType.LAZY, optional = true) @JoinColumn(name = "id_cuenta_objeto") @DescriptionsList(descriptionProperties = "usuario")
    private CuentaUsuario cuentaObjeto;

    @Required @Enumerated(EnumType.STRING) @Column(nullable = false, length = 32)
    private TipoEvento tipo;

    @Column(nullable = false)
    private LocalDateTime instante;

    @Lob @Column(name = "valor_anterior")
    private String valorAnterior;

    @Lob @Column(name = "valor_nuevo")
    private String valorNuevo;

    @Column(name = "motivo", length = 500)
    private String motivo;

    public Long getIdEvento() { return idEvento; }
    public void setIdEvento(Long value) { idEvento = value; }

    public CuentaUsuario getAutor() { return autor; }
    public void setAutor(CuentaUsuario value) { autor = value; }

    public OrdenReparacion getOrden() { return orden; }
    public void setOrden(OrdenReparacion value) { orden = value; }

    public CuentaUsuario getCuentaObjeto() { return cuentaObjeto; }
    public void setCuentaObjeto(CuentaUsuario value) { cuentaObjeto = value; }

    public TipoEvento getTipo() { return tipo; }
    public void setTipo(TipoEvento value) { tipo = value; }

    public LocalDateTime getInstante() { return instante; }
    public void setInstante(LocalDateTime value) { instante = value; }

    public String getValorAnterior() { return valorAnterior; }
    public void setValorAnterior(String value) { valorAnterior = value; }

    public String getValorNuevo() { return valorNuevo; }
    public void setValorNuevo(String value) { valorNuevo = value; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String value) { motivo = value; }

    @AssertTrue(message = "El evento requiere exactamente un destino.")
    private boolean isDestinoValido() { return (orden != null) != (cuentaObjeto != null); }

    @AssertTrue(message = "La reasignación y el cambio de estimación requieren un motivo de al menos cinco caracteres.")
    private boolean isMotivoValido() {
        return (tipo != TipoEvento.REASIGNACION && tipo != TipoEvento.CAMBIO_ESTIMACION) ||
            (motivo != null && motivo.trim().length() >= 5);
    }
    @PrePersist
    private void fechar() { instante = LocalDateTime.now(ZoneOffset.UTC); }

}
