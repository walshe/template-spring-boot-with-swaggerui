package walshe.templatespringboot.controller;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import walshe.templatespringboot.entities.ExampleEntity;
import walshe.templatespringboot.services.ExampleEntityService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/examples")
public class ExampleEntityController {

    private final ExampleEntityService exampleEntityService;

    public ExampleEntityController(ExampleEntityService exampleEntityService) {
        this.exampleEntityService = exampleEntityService;
    }

    @GetMapping
    public List<ExampleEntity> getAllExampleEntities() {
        return exampleEntityService.findAll();
    }

    @GetMapping("/{id}")
    public ExampleEntity getExampleEntityById(@PathVariable Long id) {
        return exampleEntityService.findById(id).orElseThrow(RuntimeException::new);
    }

    @PostMapping
    public ResponseEntity<ExampleEntity> createExampleEntity(@Valid @RequestBody ExampleEntity exampleEntity) {
        ExampleEntity savedExampleEntity = exampleEntityService.save(exampleEntity);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedExampleEntity.getId())
                .toUri();
        return ResponseEntity.created(location).body(savedExampleEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateExampleEntity(@PathVariable Long id, @Valid @RequestBody ExampleEntity exampleEntity) {
        exampleEntityService.update(id, exampleEntity);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> patchExampleEntity(@PathVariable Long id, @RequestBody ExampleEntity exampleEntity) {
        exampleEntityService.patch(id, exampleEntity);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExampleEntity(@PathVariable Long id) {
        exampleEntityService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
