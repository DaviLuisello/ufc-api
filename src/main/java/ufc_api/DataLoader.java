package ufc_api;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ufc_api.model.CategoriaPeso;
import ufc_api.model.Lutador;
import ufc_api.repository.LutadorRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarLutadoresIniciais(LutadorRepository lutadorRepository) {
        return args -> {
            // Só carrega se o banco estiver vazio (evita duplicar se mudar para PostgreSQL depois)
            if (lutadorRepository.count() == 0) {
                Lutador poatan = new Lutador("Alex Pereira", "Poatan", CategoriaPeso.PESO_PESADO, 14, 4, 0, 0);
                Lutador gane = new Lutador("Ciryl Gane", "Bon Gamin", CategoriaPeso.PESO_PESADO, 15, 2, 0, 1);
                Lutador aspinall = new Lutador("Tom Aspinall", "Honey Badger", CategoriaPeso.PESO_PESADO, 15, 3, 0, 0);
                Lutador pavlovich = new Lutador("Sergei Pavlovich", "Pavlovich", CategoriaPeso.PESO_PESADO, 21, 4, 0, 0);
                Lutador volkov = new Lutador("Alexander Volkov", "Drago", CategoriaPeso.PESO_PESADO, 41, 11, 0, 0);
                Lutador blaydes = new Lutador("Curtis Blaydes", "Razor", CategoriaPeso.PESO_PESADO, 20, 6, 0, 1);
                Lutador malhadinho = new Lutador("Josh Hokit", "Bad man", CategoriaPeso.PESO_PESADO, 10, 1, 0, 0);
                Lutador lewis = new Lutador("Johnny Walker", "Homem das Cavernas", CategoriaPeso.PESO_PESADO, 24, 10, 0, 0);

                // Se já quiser que alguém comece como campeão, descomente a linha abaixo:
                // gane.setCampeao(true);

                lutadorRepository.saveAll(List.of(
                        poatan, gane, aspinall, pavlovich, volkov, blaydes, malhadinho, lewis
                ));
            }
        };
    }
}