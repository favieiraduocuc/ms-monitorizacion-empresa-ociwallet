package cl.duoc.empresa.monitorizacion.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import cl.duoc.empresa.monitorizacion.dto.HorarioDTO;
import cl.duoc.empresa.monitorizacion.dto.UbicacionDTO;
import cl.duoc.empresa.monitorizacion.entity.HorarioEntity;
import cl.duoc.empresa.monitorizacion.entity.UbicacionEntity;
import cl.duoc.empresa.monitorizacion.repository.HorarioRepository;
import cl.duoc.empresa.monitorizacion.repository.UbicacionRepository;

@Service
public class PersistenciaService {

    private static final Logger log = LoggerFactory.getLogger(PersistenciaService.class);

    private final UbicacionRepository ubicacionRepo;
    private final HorarioRepository horarioRepo;

    public PersistenciaService(UbicacionRepository ubicacionRepo, HorarioRepository horarioRepo) {
        this.ubicacionRepo = ubicacionRepo;
        this.horarioRepo = horarioRepo;
    }

    public void guardarUbicacion(UbicacionDTO u) {
        if (u == null) {
			return;
		}
        ubicacionRepo.save(new UbicacionEntity(u.getVehicleId(), u.getLat(), u.getLon(), u.getTimestamp()));
        log.info("Persistida UBICACION vehicleId={}", u.getVehicleId());
    }

    public void guardarHorario(HorarioDTO h) {
        if (h == null) {
			return;
		}
        horarioRepo.save(new HorarioEntity(h.getVehicleId(), h.getLugar(), h.getEtaMin(), h.getTimestamp()));
        log.info("Persistido HORARIO vehicleId={} lugar={}", h.getVehicleId(), h.getLugar());
    }
}
