package cl.duoc.empresa.monitorizacion.dto;

import java.time.Instant;

public class HorarioDTO {
    private String vehicleId;
    private String lugar;
    private Integer etaMin;
    private Instant timestamp;

    public HorarioDTO() {}
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
    public Integer getEtaMin() { return etaMin; }
    public void setEtaMin(Integer etaMin) { this.etaMin = etaMin; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
