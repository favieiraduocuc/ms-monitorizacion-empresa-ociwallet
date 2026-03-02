package cl.duoc.empresa.monitorizacion.dto;

import java.time.Instant;

public class UbicacionDTO {
    private String vehicleId;
    private Double lat;
    private Double lon;
    private Instant timestamp;

    public UbicacionDTO() {}
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }
    public Double getLon() { return lon; }
    public void setLon(Double lon) { this.lon = lon; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
