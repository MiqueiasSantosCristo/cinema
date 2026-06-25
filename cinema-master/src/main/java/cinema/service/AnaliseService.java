package cinema.service;

import cinema.model.Analise;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnaliseService {

    private final List<Analise> analises = new ArrayList<>();
    private Long contador = 1L;

    public void salvar(Analise analise) {
        analise.setId(contador++);
        analises.add(analise);
    }

    public List<Analise> listarPorFilme(Long filmeId) {
        return analises.stream()
                .filter(a -> a.getFilmeId().equals(filmeId))
                .toList();
    }
}