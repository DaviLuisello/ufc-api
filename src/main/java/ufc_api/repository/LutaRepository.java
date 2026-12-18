package ufc_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ufc_api.model.Luta;

@Repository
public interface LutaRepository extends JpaRepository<Luta, Long> { 
}
