package br.unitins.ms_tarefa.controller;

import br.unitins.ms_tarefa.model.Tarefa;
import br.unitins.ms_tarefa.service.TarefaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @PostMapping
    public Tarefa salvar(@RequestBody Tarefa tarefa) {
        return service.salvar(tarefa);
    }

    @GetMapping
    public List<Tarefa> listar() {
        return service.listar();
    }

    @GetMapping("/disciplina/{id}")
    public List<Tarefa> buscarPorDisciplina(@PathVariable Long id) {
        return service.buscarPorDisciplina(id);
    }
} 
