package com.hotel.reservas.quartos;

import com.hotel.reservas.quartos.dto.QuartoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class QuartoValidator {
    private final QuartoRepository quartoRepository;

    public QuartoValidator(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public void validarCadastro(QuartoRequest request) {
        // Validacao explicitada aqui para manter o service enxuto e testavel.
        if (request.getNumero() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Numero do quarto e obrigatorio");
        }
        if (request.getCapacidade() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Capacidade do quarto e obrigatoria");
        }
        if (request.getTipo() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo do quarto e obrigatorio");
        }
        if (request.getPrecoHora() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preco por hora e obrigatorio");
        }
        if (quartoRepository.existsById(request.getNumero())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Numero do quarto ja cadastrado");
        }
    }

    public void validarEdicao(Integer numero) {
        if (!quartoRepository.existsById(numero)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quarto nao encontrado");
        }
    }
}
