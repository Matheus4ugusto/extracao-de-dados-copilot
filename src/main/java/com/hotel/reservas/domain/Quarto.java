package com.hotel.reservas.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "quartos")
public class Quarto {
    @Id
    @Column(name = "numero")
    private Integer numero;

    @Column(name = "capacidade", nullable = false)
    private Integer capacidade;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private QuartoTipo tipo;

    @Column(name = "preco_hora", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoHora;

    @Column(name = "tem_frigobar", nullable = false)
    private boolean temFrigobar;

    @Column(name = "tem_cafe_manha", nullable = false)
    private boolean temCafeManha;

    @Column(name = "tem_ar_condicionado", nullable = false)
    private boolean temArCondicionado;

    @Column(name = "tem_tv", nullable = false)
    private boolean temTv;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private QuartoStatus status;

    @OneToMany(mappedBy = "quarto", cascade = CascadeType.ALL, orphanRemoval = true)
    // Orphan removal garante sincronizacao entre lista de camas e persistencia.
    private List<Cama> camas = new ArrayList<>();

    protected Quarto() {
    }

    public Quarto(Integer numero, Integer capacidade, QuartoTipo tipo, BigDecimal precoHora) {
        this.numero = numero;
        this.capacidade = capacidade;
        this.tipo = tipo;
        this.precoHora = precoHora;
        this.status = QuartoStatus.LIVRE;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public QuartoTipo getTipo() {
        return tipo;
    }

    public void setTipo(QuartoTipo tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getPrecoHora() {
        return precoHora;
    }

    public void setPrecoHora(BigDecimal precoHora) {
        this.precoHora = precoHora;
    }

    public boolean isTemFrigobar() {
        return temFrigobar;
    }

    public void setTemFrigobar(boolean temFrigobar) {
        this.temFrigobar = temFrigobar;
    }

    public boolean isTemCafeManha() {
        return temCafeManha;
    }

    public void setTemCafeManha(boolean temCafeManha) {
        this.temCafeManha = temCafeManha;
    }

    public boolean isTemArCondicionado() {
        return temArCondicionado;
    }

    public void setTemArCondicionado(boolean temArCondicionado) {
        this.temArCondicionado = temArCondicionado;
    }

    public boolean isTemTv() {
        return temTv;
    }

    public void setTemTv(boolean temTv) {
        this.temTv = temTv;
    }

    public QuartoStatus getStatus() {
        return status;
    }

    public void setStatus(QuartoStatus status) {
        this.status = status;
    }

    public List<Cama> getCamas() {
        return camas;
    }

    public void setCamas(List<Cama> camas) {
        this.camas.clear();
        if (camas != null) {
            camas.forEach(this::addCama);
        }
    }

    public void addCama(Cama cama) {
        cama.setQuarto(this);
        this.camas.add(cama);
    }
}
