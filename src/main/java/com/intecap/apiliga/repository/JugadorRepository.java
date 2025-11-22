package com.intecap.apiliga.repository;

import com.intecap.apiliga.model.Jugador;
import com.intecap.apiliga.model.Position;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByPosicion(Position posicion);
}
