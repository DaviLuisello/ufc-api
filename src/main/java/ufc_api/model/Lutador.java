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
    private Integer vitorias,derrotas,empates, noContest;
    private Integer pontosRanking = 0;
    private boolean campeao = false;

    public Lutador(){}

    public Lutador(String nome, String apelido, CategoriaPeso categoria, Integer vitorias, Integer derrotas, Integer empates, Integer noContest){
        this.nome = nome;
        this.apelido = apelido;
        this.categoria = categoria;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.noContest = noContest;
        this.pontosRanking = 0;
        this.campeao = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public CategoriaPeso getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaPeso categoria) {
        this.categoria = categoria;
    }

    public Integer getVitorias() {
        return vitorias;
    }

    public void setVitorias(Integer vitorias) {
        this.vitorias = vitorias;
    }

    public Integer getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(Integer derrotas) {
        this.derrotas = derrotas;
    }

    public Integer getEmpates() {
        return empates;
    }

    public void setEmpates(Integer empates) {
        this.empates = empates;
    }

    public Integer getNoContest() {
        return noContest;
    }

    public void setNoContest(Integer noContest) {
        this.noContest = noContest;
    }

    public Integer getPontosRanking() {
        return pontosRanking;
    }

    public void setPontosRanking(Integer pontosRanking) {
        this.pontosRanking = pontosRanking;
    }

    public boolean getCampeao() {
        return campeao;
    }

    public void setCampeao(Boolean campeao) {
        this.campeao = campeao;
    }

    
}
