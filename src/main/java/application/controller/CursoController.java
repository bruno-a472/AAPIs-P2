package application.controller;

import application.model.Curso;
import application.repository.CursoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cursos")
@Tag(name = "Cursos", description = "Gerenciamento dos cursos")
public class CursoController {

    @Autowired
    private CursoRepository repoCurso;

    @Operation(summary = "Listar todos os cursos")
    @GetMapping
    public List<Curso> getAllCourses() {
        return repoCurso.findAll();
    }

    @Operation(summary = "Buscar curso por ID")
    @GetMapping("/{id}")
    public Optional<Curso> findById(@PathVariable Long id) {
        return repoCurso.findById(id);
    }

    @Operation(summary = "Cadastrar novo curso")
    @PostMapping
    public Curso create(@RequestBody Curso curso) {
        return repoCurso.save(curso);
    }

    @Operation(summary = "Atualizar curso")
    @PutMapping("/{id}")
    public Curso update(@PathVariable Long id, @RequestBody Curso cursoModificado) {
        return repoCurso.findById(id).map(existing -> {
            existing.setNome(cursoModificado.getNome());
            existing.setDescricao(cursoModificado.getDescricao());
            existing.setCargaHoraria(cursoModificado.getCargaHoraria());
            existing.setStatus(cursoModificado.getStatus());
            return repoCurso.save(existing);
        }).orElse(null);
    }

    @Operation(summary = "Deletar curso")
    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        repoCurso.deleteById(id);
    }
}