package br.edu.unime.loja.controller;

import br.edu.unime.loja.entity.Produto;
import br.edu.unime.loja.entity.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class ProdutoController {

    List<Produto> produtos = new ArrayList<>();

    public ProdutoController() {
    }

    @GetMapping("/produtos")
    public ResponseEntity<List<Produto>> obterTodos() {
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/produtos/{codigo}")
    public ResponseEntity<?> obterPeloCodigo(@PathVariable String codigo) {

        Optional<Produto> produtoSelecionado = produtos.stream().filter((Produto prod) -> prod.getCodigo().equals(codigo)).findFirst();

        if (produtoSelecionado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(produtoSelecionado.get());

    }

    @GetMapping("/api/usuario")
    public ResponseEntity<?> obterUsuarioPelaMatricula(@RequestParam int matricula) {

        List<Usuario> usuarios = Arrays.asList(
            new Usuario("1", "João Silva", "joaosilva@email.com"),
            new Usuario("2", "Maria Oliveira", "mariaoliveira@email.com"),
            new Usuario("3", "Pedro Santos", "pedrosantos@email.com")
        );

        Optional<Usuario> usuario = usuarios.stream()
            .filter(u -> u.getId().equals(String.valueOf(matricula)))
            .findFirst();

        if (usuario.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não encontrado");
        }

        return ResponseEntity.ok(usuario.get());

    }

}
