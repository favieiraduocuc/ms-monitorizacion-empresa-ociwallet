package cl.duoc.empresa.monitorizacion.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "HORARIO")
public class HorarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="VEHICLE_ID")
    private String vehicleId;

    private String lugar;

    @Column(name="ETA_MIN")
    private Integer etaMin;

    @Column(name="TS")
    private Instant timestamp;

    public HorarioEntity() {}

    public HorarioEntity(String vehicleId, String lugar, Integer etaMin, Instant timestamp) {
        this.vehicleId = vehicleId;
        this.lugar = lugar;
        this.etaMin = etaMin;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public String getVehicleId() { return vehicleId; }
    public String getLugar() { return lugar; }
    public Integer getEtaMin() { return etaMin; }
    public Instant getTimestamp() { return timestamp; }
}
