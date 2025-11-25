package application.controller;

import application.model.Aluno;
import application.repository.AlunoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "Gerenciamento dos alunos")
public class AlunoController {

    @Autowired
    private AlunoRepository repoAluno;

    @Operation(summary = "Listar todos os alunos")
    @GetMapping
    public List<Aluno> getAll() {
        return repoAluno.findAll();
    }

    @Operation(summary = "Buscar aluno por ID")
    @GetMapping("/{id}")
    public Optional<Aluno> getById(@PathVariable Long id) {
        return repoAluno.findById(id);
    }

    @Operation(summary = "Cadastrar novo aluno")
    @PostMapping
    public Aluno create(@RequestBody Aluno aluno) {
        return repoAluno.save(aluno);
    }

    @Operation(summary = "Atualizar aluno")
    @PutMapping("/{id}")
    public Aluno update(@PathVariable Long id, @RequestBody Aluno novoAluno) {
        return repoAluno.findById(id).map(existente -> {
            existente.setNome(novoAluno.getNome());
            existente.setEmail(novoAluno.getEmail());
            existente.setTelefone(novoAluno.getTelefone());
            existente.setDataMatricula(novoAluno.getDataMatricula());
            return repoAluno.save(existente);
        }).orElse(null);
    }

    @Operation(summary = "Deletar aluno")
    @DeleteMapping("/{id}")
    public void removeById(@PathVariable Long id) {
        repoAluno.deleteById(id);
    }
}