package dto;

import java.time.LocalDateTime;

public record TopicResponse (
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String status,
        String autor,
        String curso
) {}
