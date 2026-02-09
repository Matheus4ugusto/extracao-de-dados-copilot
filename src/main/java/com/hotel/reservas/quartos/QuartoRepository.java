package com.hotel.reservas.quartos;

import com.hotel.reservas.domain.Quarto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuartoRepository extends JpaRepository<Quarto, Integer> {
}
