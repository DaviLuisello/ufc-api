package ufc_api.service;

import java.util.List;
import org.springframework.stereotype.Service;
import ufc_api.model.Luta;
import ufc_api.model.Lutador;
import ufc_api.model.MetodoVitoria;
import ufc_api.repository.LutaRepository;
import ufc_api.repository.LutadorRepository;

@Service
public class LutaService {
    private final LutaRepository lutaRepository;
    private final LutadorRepository lutadorRepository;

    public LutaService(LutaRepository lutaRepository, LutadorRepository lutadorRepository) {
        this.lutaRepository = lutaRepository;
        this.lutadorRepository = lutadorRepository;
    }

    public List<Luta> listarTodas() {
        return lutaRepository.findAll();
    }

    public Luta registrarLuta(Luta luta) {
        Lutador lutadorA = lutadorRepository.findById(luta.getLutadorA().getId())
                .orElseThrow(() -> new RuntimeException("Lutador A não encontrado"));
        Lutador lutadorB = lutadorRepository.findById(luta.getLutadorB().getId())
                .orElseThrow(() -> new RuntimeException("Lutador B não encontrado"));

        if (lutadorA.getId().equals(lutadorB.getId())) {
            throw new IllegalArgumentException("Os lutadores são os mesmos");
        }
        if (lutadorA.getCategoria() != lutadorB.getCategoria()) {
            throw new IllegalArgumentException("Os lutadores precisam ser da mesma categoria");
        }

        if (luta.getMetodo() == MetodoVitoria.EMPATE) {
            lutadorA.setPontosRanking(lutadorA.getPontosRanking() + 1);
            lutadorB.setPontosRanking(lutadorB.getPontosRanking() + 1);
            lutadorA.setEmpates(lutadorA.getEmpates() + 1);
            lutadorB.setEmpates(lutadorB.getEmpates() + 1);
            luta.setVencedor(null);
        } else if (luta.getMetodo() == MetodoVitoria.NO_CONTEST) {
            lutadorA.setNoContest(lutadorA.getNoContest() + 1);
            lutadorB.setNoContest(lutadorB.getNoContest() + 1);
            luta.setVencedor(null);
        } else {
            int pontos = 0;
            if (luta.getMetodo() == MetodoVitoria.DECISAO) {
                pontos = 3;
            } else if (luta.getMetodo() == MetodoVitoria.NOCAUTE || luta.getMetodo() == MetodoVitoria.FINALIZACAO) {
                pontos = 5;
            }

            if (luta.isDisputaCinturao()) {
                pontos += 3;
            }

            if (luta.getVencedor() == null || luta.getVencedor().getId() == null) {
                throw new IllegalArgumentException("É necessário informar o vencedor para este método");
            }

            if (luta.getVencedor().getId().equals(lutadorA.getId())) {
                lutadorA.setPontosRanking(lutadorA.getPontosRanking() + pontos);
                lutadorA.setVitorias(lutadorA.getVitorias() + 1);
                lutadorB.setDerrotas(lutadorB.getDerrotas() + 1);
                luta.setVencedor(lutadorA);

                // Se for disputa de cinturão OU se o perdedor era o campeão, o cinturão muda de mão
                if (luta.isDisputaCinturao() || Boolean.TRUE.equals(lutadorB.getCampeao())) {
                    lutadorA.setCampeao(true);
                    lutadorB.setCampeao(false);
                }
            } else if (luta.getVencedor().getId().equals(lutadorB.getId())) {
                lutadorB.setPontosRanking(lutadorB.getPontosRanking() + pontos);
                lutadorB.setVitorias(lutadorB.getVitorias() + 1);
                lutadorA.setDerrotas(lutadorA.getDerrotas() + 1);
                luta.setVencedor(lutadorB);

                if (luta.isDisputaCinturao() || Boolean.TRUE.equals(lutadorA.getCampeao())) {
                    lutadorB.setCampeao(true);
                    lutadorA.setCampeao(false);
                }
            } else {
                throw new IllegalArgumentException("O vencedor deve ser um dos lutadores da luta");
            }
        }

        lutadorRepository.save(lutadorA);
        lutadorRepository.save(lutadorB);

        luta.setLutadorA(lutadorA);
        luta.setLutadorB(lutadorB);

        return lutaRepository.save(luta);
    }
}