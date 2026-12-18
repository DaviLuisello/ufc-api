package ufc_api.service;
import ufc_api.model.CategoriaPeso;
import java.util.List;
import org.springframework.stereotype.Service;
import ufc_api.repository.LutadorRepository;
import ufc_api.model.Lutador;

@Service
public class LutadorService {
    private final LutadorRepository repository;

    public LutadorService(LutadorRepository repository){
        this.repository = repository;
    }

    public Lutador cadastrar(Lutador lutador){

        if(lutador.getNome() == null){
            throw new IllegalArgumentException("O nome do lutador é obrigatorio");
        }
         if(lutador.getNome().isBlank()){
            throw new IllegalArgumentException("O nome do lutador é obrigatorio");
        }
      
        lutador.setPontosRanking(0);
        return  repository.save(lutador);
        
    }

    public List<Lutador> listarTodos(){
        return repository.findAll();
    }

    public Lutador buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Lutador não encontrado com ID:" + id));
    }

    public List<Lutador> obterRankingPorCategoria(CategoriaPeso categoria){
        return repository.findByCategoriaOrderByPontosRankingDesc(categoria);
    }
}
