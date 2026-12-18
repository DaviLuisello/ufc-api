package ufc_api.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ufc_api.model.Luta;
import ufc_api.service.LutaService;

@RestController
@RequestMapping("/lutas")
public class LutaController {
    
    private final LutaService service;

    public LutaController(LutaService service){
        this.service = service;
    }
    
    @PostMapping
    public Luta registrarLuta(@RequestBody Luta luta){
        return service.registrarLuta(luta);
    }

    @GetMapping
    public List<Luta> listarTodas(){
        return service.listarTodas();
    }
}
