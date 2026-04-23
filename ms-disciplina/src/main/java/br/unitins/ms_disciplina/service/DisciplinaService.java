package br.unitins.ms_disciplina.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.unitins.ms_disciplina.model.Disciplina;
import br.unitins.ms_disciplina.repository.DisciplinaRepository;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository repository;

    public List<Disciplina> listar() {
        return repository.findAll();
    }

    public Disciplina salvar(Disciplina disciplina) {
        return repository.save(disciplina);
    }

    public Disciplina buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
} 


