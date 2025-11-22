package com.intecap.apiliga.controller;

import com.intecap.apiliga.exception.ResourceNotFoundException;
import com.intecap.apiliga.model.Jugador;
import com.intecap.apiliga.model.Position;
import com.intecap.apiliga.repository.JugadorRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
@CrossOrigin(origins = "*")
public class JugadorController {

    private final JugadorRepository jugadorRepository;

    public JugadorController(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    @PostMapping
    public ResponseEntity<Jugador> crearJugador(@Valid @RequestBody Jugador jugador) {
        Jugador guardado = jugadorRepository.save(jugador);
        return ResponseEntity
                .created(URI.create("/api/jugadores/" + guardado.getId()))
                .body(guardado);
    }

    @GetMapping
    public ResponseEntity<List<Jugador>> listarJugadores() {
        List<Jugador> jugadores = jugadorRepository.findAll();
        return ResponseEntity.ok(jugadores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jugador> obtenerPorId(@PathVariable Long id) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jugador no encontrado con id " + id));
        return ResponseEntity.ok(jugador);
    }

    @GetMapping("/por-posicion")
    public ResponseEntity<List<Jugador>> listarPorPosicion(@RequestParam Position posicion) {
        List<Jugador> jugadores = jugadorRepository.findByPosicion(posicion);
        return ResponseEntity.ok(jugadores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Jugador> actualizarJugador(@PathVariable Long id,
                                                     @Valid @RequestBody Jugador datos) {

        Jugador existente = jugadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jugador no encontrado con id " + id));

        existente.setNombre(datos.getNombre());
        existente.setDorsal(datos.getDorsal());
        existente.setPosicion(datos.getPosicion());
        existente.setEquipo(datos.getEquipo());

        Jugador actualizado = jugadorRepository.save(existente);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarJugador(@PathVariable Long id) {
        if (!jugadorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Jugador no encontrado con id " + id);
        }
        jugadorRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
