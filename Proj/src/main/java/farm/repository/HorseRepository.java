package farm.repository;

import farm.clase.Horse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorseRepository extends JpaRepository<Horse,Long> {
}
