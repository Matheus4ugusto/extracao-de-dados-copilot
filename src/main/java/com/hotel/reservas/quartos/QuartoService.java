package com.hotel.reservas.quartos;

import com.hotel.reservas.domain.Quarto;
import com.hotel.reservas.quartos.dto.QuartoRequest;
import com.hotel.reservas.quartos.dto.QuartoResponse;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class QuartoService {
    private final QuartoRepository quartoRepository;
    private final QuartoMapper quartoMapper;
    private final QuartoValidator quartoValidator;

    public QuartoService(QuartoRepository quartoRepository, QuartoMapper quartoMapper, QuartoValidator quartoValidator) {
        this.quartoRepository = quartoRepository;
        this.quartoMapper = quartoMapper;
        this.quartoValidator = quartoValidator;
    }

    public QuartoResponse cadastrar(QuartoRequest request) {
        // Orquestra fluxo: valida, mapeia e persiste.
        quartoValidator.validarCadastro(request);
        Quarto quarto = quartoMapper.toEntity(request);
        quartoRepository.save(quarto);
        return quartoMapper.toResponse(quarto);
    }

    public QuartoResponse editar(Integer numero, QuartoRequest request) {
        quartoValidator.validarEdicao(numero);
        Quarto quarto = quartoRepository.findById(numero).orElseThrow();
        quartoMapper.aplicarAtributos(quarto, request);
        quartoRepository.save(quarto);
        return quartoMapper.toResponse(quarto);
    }

    public List<QuartoResponse> listar() {
        return quartoRepository.findAll().stream()
            .map(quartoMapper::toResponse)
            .collect(Collectors.toList());
    }
}
