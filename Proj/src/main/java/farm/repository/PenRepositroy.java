package farm.repository;

import farm.clase.Pen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PenRepositroy extends JpaRepository<Pen,Long> {
}
