package ufc_api.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;


@Entity
public class Luta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Lutador lutadorA;
    @ManyToOne
    private Lutador lutadorB;
    @ManyToOne
    private Lutador vencedor;

    @Enumerated(EnumType.STRING)
    private MetodoVitoria metodo;

    private LocalDate data;
    private boolean disputaCinturao;

    public Luta() {}

    public Luta(Lutador lutadorA,Lutador lutadorB, Lutador vencedor, MetodoVitoria metodo, LocalDate data, boolean disputaCinturao) {
        this.lutadorA = lutadorA;
        this.lutadorB = lutadorB;
        this.vencedor = vencedor;
        this.metodo = metodo;
        this.data = data;
        this.disputaCinturao = disputaCinturao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Lutador getLutadorA() {
        return lutadorA;
    }

    public void setLutadorA(Lutador lutadorA) {
        this.lutadorA = lutadorA;
    }

    public Lutador getLutadorB() {
        return lutadorB;
    }

    public void setLutadorB(Lutador lutadorB) {
        this.lutadorB = lutadorB;
    }

    public Lutador getVencedor() {
        return vencedor;
    }

    public void setVencedor(Lutador vencedor) {
        this.vencedor = vencedor;
    }

    public MetodoVitoria getMetodo() {
        return metodo;
    }

    public void setMetodo(MetodoVitoria metodo) {
        this.metodo = metodo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public boolean isDisputaCinturao() {
        return disputaCinturao;
    }

    public void setDisputaCinturao(boolean disputaCinturao) {
        this.disputaCinturao = disputaCinturao;
    }

    

    
}
