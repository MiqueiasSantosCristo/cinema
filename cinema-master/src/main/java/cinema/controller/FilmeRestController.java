package cinema.controller;

import cinema.model.Filme;
import cinema.repository.FilmeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filmes")
public class FilmeRestController {

    private final FilmeRepository repository;

    public FilmeRestController(FilmeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Filme> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Filme salvar(@RequestBody Filme filme) {
        return repository.save(filme);
    }

    @PutMapping("/{id}")
    public Filme atualizar(@PathVariable Long id,
                           @RequestBody Filme filme) {

        filme.setId(id);
        return repository.save(filme);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repository.deleteById(id);
    }
}