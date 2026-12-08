package ec.edu.udla.fixcontrol.model;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.*;
import org.openxava.annotations.*;

@Entity
@Table(name = "orden_reparacion")
@View(members = "folio, estado; dispositivo; tecnico; problema; ingreso; estimacion; diagnostico; trabajo; finalizadaEn; eventos")
@Tab(properties = "folio, dispositivo.codigoEquipo, tecnico.nombre, estado, ingreso, estimacion.entrega")
public class OrdenReparacion {

    @Id @Column(name = "folio", length = 24, updatable = false) @DefaultValueCalculator(FolioOrden.class) @ReadOnly
    private String folio;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "codigo_equipo", nullable = false) @Required @DescriptionsList(descriptionProperties = "codigoEquipo, marca, modelo")
    private Dispositivo dispositivo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "id_tecnico", nullable = false) @Required @DescriptionsList(descriptionProperties = "nombre")
    private Tecnico tecnico;

    @Required @NotBlank @Size(min = 5, max = 1000) @Column(name = "problema", length = 1000, nullable = false)
    private String problema;

    @Required @Column(nullable = false) @DefaultValueCalculator(org.openxava.calculators.CurrentLocalDateCalculator.class)
    private LocalDate ingreso;

    @Required @Valid @Embedded
    private Estimacion estimacion = new Estimacion();

    @Required @Enumerated(EnumType.STRING) @DefaultValueCalculator(EstadoInicial.class) @Column(nullable = false, length = 16)
    private EstadoOrden estado = EstadoOrden.PENDIENTE;

    @Column(name = "diagnostico", length = 2000)
    private String diagnostico;

    @Column(name = "trabajo", length = 2000)
    private String trabajo;

    @ReadOnly @Column(name = "finalizada_en")
    private LocalDateTime finalizadaEn;

    @Hidden @Column(name = "solicitud_id", nullable = false, unique = true, length = 36, updatable = false)
    private String solicitudId;

    @Hidden @Column(name = "huella_alta", length = 32, nullable = false, updatable = false)
    private byte[] huellaAlta;

    @Hidden @Version @Column(nullable = false)
    private long version;

    @OneToMany(mappedBy = "orden") @ReadOnly @ListProperties("tipo, instante, motivo")
    private Collection<EventoAuditoria> eventos = new ArrayList<>();

    public String getFolio() { return folio; }
    public void setFolio(String value) { folio = value; }

    public Dispositivo getDispositivo() { return dispositivo; }
    public void setDispositivo(Dispositivo value) { dispositivo = value; }

    public Tecnico getTecnico() { return tecnico; }
    public void setTecnico(Tecnico value) { tecnico = value; }

    public String getProblema() { return problema; }
    public void setProblema(String value) { problema = value; }

    public LocalDate getIngreso() { return ingreso; }
    public void setIngreso(LocalDate value) { ingreso = value; }

    public Estimacion getEstimacion() { return estimacion; }
    public void setEstimacion(Estimacion value) { estimacion = value; }

    public EstadoOrden getEstado() { return estado; }
    public void setEstado(EstadoOrden value) { estado = value; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String value) { diagnostico = value; }

    public String getTrabajo() { return trabajo; }
    public void setTrabajo(String value) { trabajo = value; }

    public LocalDateTime getFinalizadaEn() { return finalizadaEn; }
    public void setFinalizadaEn(LocalDateTime value) { finalizadaEn = value; }

    public String getSolicitudId() { return solicitudId; }
    public void setSolicitudId(String value) { solicitudId = value; }

    public byte[] getHuellaAlta() { return huellaAlta; }
    public void setHuellaAlta(byte[] value) { huellaAlta = value; }

    public long getVersion() { return version; }
    public void setVersion(long value) { version = value; }

    public Collection<EventoAuditoria> getEventos() { return eventos; }
    public void setEventos(Collection<EventoAuditoria> value) { eventos = value; }

    @AssertTrue(message = "El ingreso no puede ser futuro y la entrega debe ser igual o posterior al ingreso.")
    private boolean isPeriodoValido() {
        return ingreso == null || (!ingreso.isAfter(LocalDate.now(ZoneId.of("America/Guayaquil"))) &&
            (estimacion == null || estimacion.getEntrega() == null || !estimacion.getEntrega().isBefore(ingreso)));
    }
    @AssertTrue(message = "Para finalizar se necesitan diagnóstico y trabajo de al menos cinco caracteres.")
    private boolean isCierreCompleto() {
        return estado != EstadoOrden.FINALIZADA ||
            (diagnostico != null && diagnostico.trim().length() >= 5 && trabajo != null && trabajo.trim().length() >= 5);
    }
    @PrePersist
    private void identificarAlta() throws java.security.NoSuchAlgorithmException {
        solicitudId = UUID.randomUUID().toString();
        String[] datos = {dispositivo.getCodigoEquipo(), tecnico.getIdTecnico().toString(),
            problema.trim(), ingreso.toString(), estimacion.getCostoUsd().setScale(2).toPlainString(), estimacion.getEntrega().toString()};
        java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
        for (String dato : datos) {
            byte[] bytes = dato.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            digest.update(java.nio.ByteBuffer.allocate(4).putInt(bytes.length).array());
            digest.update(bytes);
        }
        huellaAlta = digest.digest();
        fecharCierre();
    }
    @PreUpdate
    private void fecharCierre() {
        if (estado == EstadoOrden.FINALIZADA && finalizadaEn == null) finalizadaEn = LocalDateTime.now(ZoneOffset.UTC);
        if (estado != EstadoOrden.FINALIZADA) finalizadaEn = null;
    }

}
