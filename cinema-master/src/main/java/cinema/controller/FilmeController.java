package cinema.controller;

import cinema.model.Filme;
import cinema.service.FilmeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FilmeController {

    private final FilmeService filmeService;

    public FilmeController(FilmeService filmeService) {
        this.filmeService = filmeService;
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("filmes", filmeService.listar());
        return "lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("filme", new Filme());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Filme filme) {

        System.out.println("Titulo: " + filme.getTitulo());
        System.out.println("Genero: " + filme.getGenero());
        System.out.println("Diretor: " + filme.getDiretor());

        filmeService.salvar(filme);

        return "redirect:/";
    }

    @GetMapping("/filme/{id}")
    public String detalhes(@PathVariable Long id, Model model) {

        Filme filme = filmeService.buscarPorId(id);

        model.addAttribute("filme", filme);

        return "detalhes";
    }
}