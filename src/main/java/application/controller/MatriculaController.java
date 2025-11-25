package application.controller;

import application.model.Matricula;
import application.repository.MatriculaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/matriculas")
@Tag(name = "Matrículas", description = "Gerenciamento de matrículas")
public class MatriculaController {

    @Autowired
    private MatriculaRepository repoMatricula;

    @Operation(summary = "Listar todas as matrículas")
    @GetMapping
    public List<Matricula> all() {
        return repoMatricula.findAll();
    }

    @Operation(summary = "Buscar matrícula por ID")
    @GetMapping("/{id}")
    public Optional<Matricula> get(@PathVariable Long id) {
        return repoMatricula.findById(id);
    }

    @Operation(summary = "Criar nova matrícula")
    @PostMapping
    public Matricula create(@RequestBody Matricula matricula) {
        return repoMatricula.save(matricula);
    }

    @Operation(summary = "Atualizar matrícula")
    @PutMapping("/{id}")
    public Matricula update(@PathVariable Long id, @RequestBody Matricula changed) {
        return repoMatricula.findById(id).map(existing -> {
            existing.setStatus(changed.getStatus());
            if (changed.getAluno() != null) existing.setAluno(changed.getAluno());
            if (changed.getCurso() != null) existing.setCurso(changed.getCurso());
            existing.setDataMatricula(changed.getDataMatricula());
            return repoMatricula.save(existing);
        }).orElse(null);
    }

    @Operation(summary = "Deletar matrícula")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repoMatricula.deleteById(id);
    }
}