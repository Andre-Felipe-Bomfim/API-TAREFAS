package aluno.uninter.trabalho.API.TAREFAS.controller;

import aluno.uninter.trabalho.API.TAREFAS.model.Tarefa;
import aluno.uninter.trabalho.API.TAREFAS.service.TarefaService;
import jakarta.persistence.Id;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Tarefa> salvar(@RequestBody Tarefa tarefa) {
        Tarefa tarefaSalva = service.salvar(tarefa);
        return new ResponseEntity<>(tarefaSalva, HttpStatus.CREATED);
    }

    // READ: Obter uma tarefa pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> obterPorId(@PathVariable Long id) {
        return service.obterPorId(id)
                .map(tarefaEncontrada -> new ResponseEntity<>(tarefaEncontrada, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<List<Tarefa>> obterTodos() {
        List<Tarefa> tarefas = service.obterTodos();
        return new ResponseEntity<>(tarefas, HttpStatus.OK);
    }

    // UPDATE: Atualizar uma tarefa existente
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        try {
            Tarefa tarefaAtualizada = service.atualizar(tarefa, id);
            return new ResponseEntity<>(tarefaAtualizada, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // DELETE: Deletar uma tarefa pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content é o status ideal para delete
    }
}
