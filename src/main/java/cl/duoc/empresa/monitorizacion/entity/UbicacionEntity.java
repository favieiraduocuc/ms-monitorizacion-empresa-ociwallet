package cl.duoc.empresa.monitorizacion.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UBICACION")
public class UbicacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="VEHICLE_ID")
    private String vehicleId;

    private Double lat;
    private Double lon;

    @Column(name="TS")
    private Instant timestamp;

    public UbicacionEntity() {}

    public UbicacionEntity(String vehicleId, Double lat, Double lon, Instant timestamp) {
        this.vehicleId = vehicleId;
        this.lat = lat;
        this.lon = lon;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public String getVehicleId() { return vehicleId; }
    public Double getLat() { return lat; }
    public Double getLon() { return lon; }
    public Instant getTimestamp() { return timestamp; }
}
