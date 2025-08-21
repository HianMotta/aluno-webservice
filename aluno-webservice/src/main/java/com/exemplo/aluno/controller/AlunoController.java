package com.exemplo.aluno.controller;

import com.exemplo.aluno.model.Aluno;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private Map<Integer, Aluno> repositorio = new HashMap<>();

    public AlunoController() {
        repositorio.put(1, new Aluno(1, "João", 20));
        repositorio.put(2, new Aluno(2, "Maria", 22));
        repositorio.put(3, new Aluno(3, "Ana", 19));
    }

    @GetMapping
    public Collection<Aluno> listar() {
        return repositorio.values();
    }

    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable int id) {
        return repositorio.get(id);
    }

    @PostMapping
    public Aluno inserir(@RequestBody Aluno aluno) {
        repositorio.put(aluno.getIdaluno(), aluno);
        return aluno;
    }

    @PutMapping("/{id}")
    public Aluno alterar(@PathVariable int id, @RequestBody Aluno aluno) {
        if (repositorio.containsKey(id)) {
            aluno.setIdaluno(id);
            repositorio.put(id, aluno);
            return aluno;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable int id) {
        if (repositorio.remove(id) != null) {
            return "Aluno com id " + id + " removido com sucesso.";
        }
        return "Aluno não encontrado.";
    }
}
