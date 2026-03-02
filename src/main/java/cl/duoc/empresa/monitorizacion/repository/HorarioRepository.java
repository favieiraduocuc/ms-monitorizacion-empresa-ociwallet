package cl.duoc.empresa.monitorizacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.empresa.monitorizacion.entity.HorarioEntity;

public interface HorarioRepository extends JpaRepository<HorarioEntity, Long> {}
