package service;

import dto.TopicRequest;
import dto.TopicResponse;
import model.Topic;
import org.springframework.stereotype.Service;
import repository.TopicRepository;

import java.time.LocalDateTime;

@Service
public class TopicService {
    private final TopicRepository repository;

    public TopicService(TopicRepository repository) {
        this.repository = repository;
    }

    public TopicResponse crearTopic(TopicRequest request) {
        repository.findByTituloAndMensaje(request.titulo(), request.mensaje())
                .ifPresent(t -> { throw new RuntimeException("Tópico duplicado"); });

        Topic topic = Topic.builder()
                .titulo(request.titulo())
                .mensaje(request.mensaje())
                .fechaCreacion(LocalDateTime.now())
                .status("ACTIVO")
                .autor(request.autor())
                .curso(request.curso())
                .build();

        repository.save(topic);

        return new TopicResponse(
                topic.getId(),
                topic.getTitulo(),
                topic.getMensaje(),
                topic.getFechaCreacion(),
                topic.getStatus(),
                topic.getAutor(),
                topic.getCurso()
        );
    }
}
