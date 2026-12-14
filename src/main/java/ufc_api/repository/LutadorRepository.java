package ufc_api.repository;

import ufc_api.model.Lutador;
import ufc_api.model.CategoriaPeso;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LutadorRepository extends JpaRepository<Lutador, Long>{
    
    List<Lutador> findByCategoria(CategoriaPeso categoria);
    
    List<Lutador> findByCategoriaOrderByPontosRankingDesc(CategoriaPeso categoria);

}

