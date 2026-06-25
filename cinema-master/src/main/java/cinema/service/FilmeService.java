package cinema.service;

import cinema.model.Filme;
import cinema.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    public List<Filme> listar() {
        return repository.findAll();
    }

    public void salvar(Filme filme) {
        repository.save(filme);
    }

    public Filme buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}