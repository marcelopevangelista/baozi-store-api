package com.example.baozistore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.baozistore.model.Produto;
import com.example.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoRepository repository;

	ProdutoController(ProdutoRepository repository) {
		this.repository = repository;
	}

	// POST /produtos - cria um produto
	@PostMapping
	public ResponseEntity<Produto> create(@RequestBody Produto produto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(produto));
	}

	// GET /produtos - lista todos os produtos
	@GetMapping
	public List<Produto> findAll() {
		return repository.findAll();
	}

	// GET /produtos/{id} - consulta um produto pelo ID
	@GetMapping("/{id}")
	public ResponseEntity<Produto> findById(@PathVariable long id) {
		return repository.findById(id).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// PUT /produtos/{id} - atualiza um produto (opcional)
	@PutMapping("/{id}")
	public ResponseEntity<Produto> update(@PathVariable long id, @RequestBody Produto produto) {
		return repository.findById(id).map(registro -> {
			registro.setNome(produto.getNome());
			registro.setPreco(produto.getPreco());
			registro.setEstoque(produto.getEstoque());
			return ResponseEntity.ok(repository.save(registro));
		}).orElse(ResponseEntity.notFound().build());
	}

	// DELETE /produtos/{id} - apaga um produto
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable long id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.ok().build();
	}
}
