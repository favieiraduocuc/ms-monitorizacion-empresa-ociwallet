package cl.duoc.empresa.monitorizacion.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cl.duoc.empresa.monitorizacion.dto.HorarioDTO;
import cl.duoc.empresa.monitorizacion.service.PersistenciaService;

@Component
public class HorarioConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(HorarioConsumer.class);

    private final PersistenciaService service;
    private final ObjectMapper objectMapper;

    public HorarioConsumer(PersistenciaService service,
                           ObjectMapper objectMapper) {
        this.service = service;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
        topics = "${empresa.kafka.topic.horarios}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(String payload) {
        try {
            HorarioDTO dto =
                objectMapper.readValue(payload, HorarioDTO.class);

            service.guardarHorario(dto);

        } catch (Exception e) {
            log.error(
                "Error procesando mensaje de horario. Payload={}",
                payload,
                e
            );
        }
    }
}