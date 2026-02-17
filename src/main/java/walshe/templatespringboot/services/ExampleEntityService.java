package walshe.templatespringboot.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import walshe.templatespringboot.entities.ExampleEntity;
import walshe.templatespringboot.repositories.ExampleEntityRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ExampleEntityService {

    private final ExampleEntityRepository exampleEntityRepository;

    public Optional<ExampleEntity> findById(Long id) {
        return exampleEntityRepository.findById(id);
    }

    public ExampleEntity save(ExampleEntity exampleEntity) {
        return exampleEntityRepository.save(exampleEntity);
    }

    public void update(Long id, ExampleEntity exampleEntityDetails) {
        exampleEntityDetails.setId(id);
        exampleEntityRepository.save(exampleEntityDetails);
    }

    public void patch(Long id, ExampleEntity exampleEntityDetails) {
        ExampleEntity existingExampleEntity = exampleEntityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ExampleEntity not found"));
        
        if (exampleEntityDetails.getFirstName() != null) {
            existingExampleEntity.setFirstName(exampleEntityDetails.getFirstName());
        }
        if (exampleEntityDetails.getLastName() != null) {
            existingExampleEntity.setLastName(exampleEntityDetails.getLastName());
        }
        
        exampleEntityRepository.save(existingExampleEntity);
    }

    public void delete(Long id) {
        exampleEntityRepository.deleteById(id);
    }

    public List<ExampleEntity> findAll() {
        return exampleEntityRepository.findAll();
    }
}
