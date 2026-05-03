package com.projeto.todoapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final List<Tarefa> tarefas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);

    // Construtor: já coloca 2 tarefas de exemplo
    public TarefaController() {
        tarefas.add(new Tarefa(contador.getAndIncrement(), "Estudar Spring Boot", false));
        tarefas.add(new Tarefa(contador.getAndIncrement(), "Fazer exercício do Postman", false));
    }

    // GET /tarefas — lista todas
    @GetMapping
    public List<Tarefa> listarTodas() {
        return tarefas;
    }

    // GET /tarefas/{id} — busca por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        return tarefas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /tarefas — cria nova tarefa
    @PostMapping
    public ResponseEntity<Tarefa> criar(@RequestBody Tarefa novaTarefa) {
        novaTarefa.setId(contador.getAndIncrement());
        tarefas.add(novaTarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }

    // DELETE /tarefas/{id} — remove tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removido = tarefas.removeIf(t -> t.getId().equals(id));
        if (removido) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}