package aluno.uninter.trabalho.API.TAREFAS.repository;

import aluno.uninter.trabalho.API.TAREFAS.model.Tarefa;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
