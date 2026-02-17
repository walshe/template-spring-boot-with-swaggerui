package walshe.templatespringboot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import walshe.templatespringboot.entities.HolidayLookup;

public interface HolidayLookupRepository
        extends JpaRepository<HolidayLookup, Long> {
}
