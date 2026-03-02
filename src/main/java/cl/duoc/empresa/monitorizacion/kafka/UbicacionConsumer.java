package cl.duoc.empresa.monitorizacion.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cl.duoc.empresa.monitorizacion.dto.UbicacionDTO;
import cl.duoc.empresa.monitorizacion.service.PersistenciaService;

@Component
public class UbicacionConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(UbicacionConsumer.class);

    private final PersistenciaService service;
    private final ObjectMapper objectMapper;

    public UbicacionConsumer(PersistenciaService service,
                             ObjectMapper objectMapper) {
        this.service = service;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
        topics = "${empresa.kafka.topic.ubicaciones}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(String payload) {
        try {
            UbicacionDTO dto =
                    objectMapper.readValue(payload, UbicacionDTO.class);

            service.guardarUbicacion(dto);

        } catch (Exception e) {
            log.error(
                "Error procesando mensaje de ubicacion. Payload={}",
                payload,
                e
            );
        }
    }
}