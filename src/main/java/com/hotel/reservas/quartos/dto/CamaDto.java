package com.hotel.reservas.quartos.dto;

import com.hotel.reservas.domain.CamaTipo;

public class CamaDto {
    private CamaTipo tipo;
    private int quantidade;

    public CamaDto() {
    }

    public CamaDto(CamaTipo tipo, int quantidade) {
        this.tipo = tipo;
        this.quantidade = quantidade;
    }

    public CamaTipo getTipo() {
        return tipo;
    }

    public void setTipo(CamaTipo tipo) {
        this.tipo = tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
