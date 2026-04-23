package br.unitins.ms_tarefa.service;

import br.unitins.ms_tarefa.model.Tarefa;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class TarefaService {

    @Value("${URL_DISC:http://host.containers.internal:8081/disciplinas/}") 

    private String urlDisciplina;

    private List<Tarefa> lista = new ArrayList<>();

    public Tarefa salvar(Tarefa tarefa) {
        RestTemplate restTemplate = new RestTemplate();

        String url = urlDisciplina + tarefa.getDisciplinaId();
        Object disciplina = restTemplate.getForObject(url, Object.class);

        if (disciplina != null) {
            lista.add(tarefa);
            return tarefa;
        }

        return null;
    }

    public List<Tarefa> listar() {
        return lista;
    }

    public List<Tarefa> buscarPorDisciplina(Long id) {
        return lista.stream()
                .filter(t -> t.getDisciplinaId().equals(id))
                .toList();
    }
} 
