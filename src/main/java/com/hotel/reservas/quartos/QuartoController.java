package com.hotel.reservas.quartos;

import com.hotel.reservas.quartos.dto.QuartoRequest;
import com.hotel.reservas.quartos.dto.QuartoResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quartos")
public class QuartoController {
    private final QuartoService quartoService;

    public QuartoController(QuartoService quartoService) {
        this.quartoService = quartoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuartoResponse cadastrar(@RequestBody QuartoRequest request) {
        return quartoService.cadastrar(request);
    }

    @PutMapping("/{numero}")
    public QuartoResponse editar(@PathVariable Integer numero, @RequestBody QuartoRequest request) {
        return quartoService.editar(numero, request);
    }

    @GetMapping
    public List<QuartoResponse> listar() {
        return quartoService.listar();
    }
}
