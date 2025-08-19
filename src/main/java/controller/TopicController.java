package controller;

import dto.TopicRequest;
import dto.TopicResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.TopicService;

@RestController
@RequestMapping("/topicos")
public class TopicController {
    private final TopicService service;

    public TopicController(TopicService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TopicResponse> crearTopico(@RequestBody @Valid TopicRequest request) {
        TopicResponse response = service.crearTopic(request);
        return ResponseEntity.ok(response);
    }
}
