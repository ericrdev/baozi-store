package br.com.baozistore.controller;
import br.com.baozistore.model.Produto; import br.com.baozistore.repository.ProdutoRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/produtos")
public class ProdutoController {
 private final ProdutoRepository repo; public ProdutoController(ProdutoRepository repo){this.repo=repo;}
 @PostMapping public ResponseEntity<Produto> criar(@RequestBody Produto p){return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));}
 @GetMapping public List<Produto> listar(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Produto> buscar(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> apagar(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
