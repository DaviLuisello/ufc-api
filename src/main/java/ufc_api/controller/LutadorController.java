package ufc_api.controller;
import ufc_api.model.CategoriaPeso;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ufc_api.service.LutadorService;
import ufc_api.model.Lutador;

@RestController
@RequestMapping("/lutadores")
public class LutadorController {
    private final LutadorService service;
    
    public LutadorController(LutadorService service){
        this.service = service;
    }

    @PostMapping
    public Lutador cadastrar(@RequestBody Lutador lutador){
        return service.cadastrar(lutador);

    }

    @GetMapping
    public List<Lutador> listarTodos(){
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Lutador buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @GetMapping("/ranking/{categoria}")
public List<Lutador> obterRanking(@PathVariable CategoriaPeso categoria){
    return service.obterRankingPorCategoria(categoria);
}

}
