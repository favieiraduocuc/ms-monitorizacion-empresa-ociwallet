package cl.duoc.empresa.monitorizacion.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.empresa.monitorizacion.repository.HorarioRepository;
import cl.duoc.empresa.monitorizacion.repository.UbicacionRepository;

@RestController
@RequestMapping("/api")
public class MonitorizacionController {

    private final UbicacionRepository ubicacionRepo;
    private final HorarioRepository horarioRepo;

    public MonitorizacionController(UbicacionRepository ubicacionRepo, HorarioRepository horarioRepo) {
        this.ubicacionRepo = ubicacionRepo;
        this.horarioRepo = horarioRepo;
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/ubicaciones")
    public Object ubicaciones() {
        return ubicacionRepo.findAll();
    }

    @GetMapping("/horarios")
    public Object horarios() {
        return horarioRepo.findAll();
    }
}
