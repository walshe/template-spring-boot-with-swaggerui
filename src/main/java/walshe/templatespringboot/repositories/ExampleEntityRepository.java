package walshe.templatespringboot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import walshe.templatespringboot.entities.ExampleEntity;

public interface ExampleEntityRepository extends JpaRepository<ExampleEntity, Long> {
}
