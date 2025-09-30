package aluno.uninter.trabalho.API.TAREFAS.service;

import aluno.uninter.trabalho.API.TAREFAS.model.Tarefa;
import aluno.uninter.trabalho.API.TAREFAS.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {
    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public Optional<Tarefa> obterPorId(Long id){
        return repository.findById(id);
    }

    public Tarefa salvar(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    public List<Tarefa> obterTodos() {
        return repository.findAll();
    }

    public void deletar (Long id){
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Tarefa não encontrada para o id: " + id);
        }
        repository.deleteById(id);
    }

    public Tarefa atualizar(Tarefa tarefa, Long id) {
        Tarefa tarefaExistente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada para o id: " + id));

        // 2. Atualiza os campos da tarefa existente com os novos dados
        tarefaExistente.setNome(tarefa.getNome());
        tarefaExistente.setResponsavel(tarefa.getResponsavel());
        tarefaExistente.setDataEntrega(tarefa.getDataEntrega());

        return repository.save(tarefaExistente);
    }
}
