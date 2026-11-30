package br.com.baozistore.controller;
import br.com.baozistore.model.Pedido; import br.com.baozistore.repository.PedidoRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/pedidos")
public class PedidoController {
 private final PedidoRepository repo; public PedidoController(PedidoRepository repo){this.repo=repo;}
 @PostMapping public ResponseEntity<Pedido> criar(@RequestBody Pedido p){return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));}
 @GetMapping public List<Pedido> listar(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Pedido> buscar(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> apagar(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
