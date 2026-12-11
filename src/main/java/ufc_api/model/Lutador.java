package ufc_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;


@Entity
public class Lutador {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String apelido;
    @Enumerated(EnumType.STRING)
    private CategoriaPeso categoria;
    private int vitorias,derrotas,empates, noContest;
    private int pontosRanking = 0;

    public Lutador(){}

    public Lutador(String nome, String apelido, CategoriaPeso categoria, int vitorias, int derrotas, int empates, int noContest){
        this.nome = nome;
        this.apelido = apelido;
        this.categoria = categoria;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.noContest = noContest;
        this.pontosRanking = 0;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getApelido() {
        return apelido;
    }

    public CategoriaPeso getCategoria() {
        return categoria;
    }

    public int getVitorias() {
        return vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public int getNoContest() {
        return noContest;
    }

    public int getPontosRanking() {
        return pontosRanking;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public void setCategoria(CategoriaPeso categoria) {
        this.categoria = categoria;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }

    public void setNoContest(int noContest) {
        this.noContest = noContest;
    }

    public void setPontosRanking(int pontosRanking) {
        this.pontosRanking = pontosRanking;
    }
}
