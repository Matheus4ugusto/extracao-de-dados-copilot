package com.hotel.reservas.quartos;

import com.hotel.reservas.domain.Cama;
import com.hotel.reservas.domain.Quarto;
import com.hotel.reservas.domain.QuartoStatus;
import com.hotel.reservas.quartos.dto.CamaDto;
import com.hotel.reservas.quartos.dto.QuartoRequest;
import com.hotel.reservas.quartos.dto.QuartoResponse;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class QuartoMapper {
    public Quarto toEntity(QuartoRequest request) {
        // Mantem a criacao centralizada para evitar logica duplicada no service.
        Quarto quarto = new Quarto(request.getNumero(), request.getCapacidade(), request.getTipo(), request.getPrecoHora());
        aplicarAtributos(quarto, request);
        return quarto;
    }

    public void aplicarAtributos(Quarto quarto, QuartoRequest request) {
        if (request.getCapacidade() != null) {
            quarto.setCapacidade(request.getCapacidade());
        }
        if (request.getTipo() != null) {
            quarto.setTipo(request.getTipo());
        }
        if (request.getPrecoHora() != null) {
            quarto.setPrecoHora(request.getPrecoHora());
        }
        if (request.getTemFrigobar() != null) {
            quarto.setTemFrigobar(request.getTemFrigobar());
        }
        if (request.getTemCafeManha() != null) {
            quarto.setTemCafeManha(request.getTemCafeManha());
        }
        if (request.getTemArCondicionado() != null) {
            quarto.setTemArCondicionado(request.getTemArCondicionado());
        }
        if (request.getTemTv() != null) {
            quarto.setTemTv(request.getTemTv());
        }
        if (request.getStatus() != null) {
            quarto.setStatus(request.getStatus());
        } else if (quarto.getStatus() == null) {
            quarto.setStatus(QuartoStatus.LIVRE);
        }
        if (request.getCamas() != null) {
            List<Cama> camas = request.getCamas().stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
            quarto.setCamas(camas);
        }
    }

    public QuartoResponse toResponse(Quarto quarto) {
        QuartoResponse response = new QuartoResponse();
        response.setNumero(quarto.getNumero());
        response.setTipo(quarto.getTipo());
        response.setPrecoHora(quarto.getPrecoHora());
        response.setStatus(quarto.getStatus());
        response.setCamas(quarto.getCamas().stream()
            .map(cama -> new CamaDto(cama.getTipo(), cama.getQuantidade()))
            .collect(Collectors.toList()));
        return response;
    }

    private Cama toEntity(CamaDto dto) {
        // Cama e valor agregado do quarto e nasce do DTO.
        return new Cama(dto.getTipo(), dto.getQuantidade());
    }
}
