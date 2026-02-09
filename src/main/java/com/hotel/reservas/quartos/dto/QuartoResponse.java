package com.hotel.reservas.quartos.dto;

import com.hotel.reservas.domain.QuartoStatus;
import com.hotel.reservas.domain.QuartoTipo;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class QuartoResponse {
    private Integer numero;
    private QuartoTipo tipo;
    private BigDecimal precoHora;
    private QuartoStatus status;
    private List<CamaDto> camas = new ArrayList<>();

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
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
