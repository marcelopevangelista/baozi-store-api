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

import com.example.baozistore.model.Cliente;
import com.example.baozistore.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

	private final ClienteRepository repository;

	ClienteController(ClienteRepository repository) {
		this.repository = repository;
	}

	// POST /clientes - cria um cliente
	@PostMapping
	public ResponseEntity<Cliente> create(@RequestBody Cliente cliente) {
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(cliente));
	}

	// GET /clientes - lista todos os clientes
	@GetMapping
	public List<Cliente> findAll() {
		return repository.findAll();
	}

	// GET /clientes/{id} - consulta um cliente pelo ID
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> findById(@PathVariable long id) {
		return repository.findById(id).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// PUT /clientes/{id} - atualiza um cliente (opcional)
	@PutMapping("/{id}")
	public ResponseEntity<Cliente> update(@PathVariable long id, @RequestBody Cliente cliente) {
		return repository.findById(id).map(registro -> {
			registro.setNome(cliente.getNome());
			registro.setClienteDesde(cliente.getClienteDesde());
			return ResponseEntity.ok(repository.save(registro));
		}).orElse(ResponseEntity.notFound().build());
	}

	// DELETE /clientes/{id} - apaga um cliente
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable long id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.ok().build();
	}
}
