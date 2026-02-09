package com.hotel.reservas.quartos.dto;

import com.hotel.reservas.domain.QuartoStatus;
import com.hotel.reservas.domain.QuartoTipo;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class QuartoRequest {
    private Integer numero;
    private Integer capacidade;
    private QuartoTipo tipo;
    private BigDecimal precoHora;
    private Boolean temFrigobar;
    private Boolean temCafeManha;
    private Boolean temArCondicionado;
    private Boolean temTv;
    private QuartoStatus status;
    private List<CamaDto> camas = new ArrayList<>();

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

    public Boolean getTemFrigobar() {
        return temFrigobar;
    }

    public void setTemFrigobar(Boolean temFrigobar) {
        this.temFrigobar = temFrigobar;
    }

    public Boolean getTemCafeManha() {
        return temCafeManha;
    }

    public void setTemCafeManha(Boolean temCafeManha) {
        this.temCafeManha = temCafeManha;
    }

    public Boolean getTemArCondicionado() {
        return temArCondicionado;
    }

    public void setTemArCondicionado(Boolean temArCondicionado) {
        this.temArCondicionado = temArCondicionado;
    }

    public Boolean getTemTv() {
        return temTv;
    }

    public void setTemTv(Boolean temTv) {
        this.temTv = temTv;
    }

    public QuartoStatus getStatus() {
        return status;
    }

    public void setStatus(QuartoStatus status) {
        this.status = status;
    }

    public List<CamaDto> getCamas() {
        return camas;
    }

    public void setCamas(List<CamaDto> camas) {
        this.camas = camas;
    }
}
