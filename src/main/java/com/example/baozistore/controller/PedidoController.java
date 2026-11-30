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

import com.example.baozistore.model.Pedido;
import com.example.baozistore.repository.ClienteRepository;
import com.example.baozistore.repository.PedidoRepository;
import com.example.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoRepository repository;
	private final ClienteRepository clienteRepository;
	private final ProdutoRepository produtoRepository;

	PedidoController(PedidoRepository repository, ClienteRepository clienteRepository,
			ProdutoRepository produtoRepository) {
		this.repository = repository;
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
	}

	// POST /pedidos - registra um pedido (um cliente compra um produto em determinada quantidade)
	@PostMapping
	public ResponseEntity<?> create(@RequestBody Pedido pedido) {
		String erro = validar(pedido);
		if (erro != null) {
			return ResponseEntity.badRequest().body(erro);
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(pedido));
	}

	// GET /pedidos - lista todos os pedidos
	@GetMapping
	public List<Pedido> findAll() {
		return repository.findAll();
	}

	// GET /pedidos/{id} - consulta um pedido pelo ID
	@GetMapping("/{id}")
	public ResponseEntity<Pedido> findById(@PathVariable long id) {
		return repository.findById(id).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// PUT /pedidos/{id} - atualiza um pedido (opcional)
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable long id, @RequestBody Pedido pedido) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		String erro = validar(pedido);
		if (erro != null) {
			return ResponseEntity.badRequest().body(erro);
		}
		pedido.setId(id);
		return ResponseEntity.ok(repository.save(pedido));
	}

	// DELETE /pedidos/{id} - apaga um pedido
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable long id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.ok().build();
	}

	// Confere se o cliente e o produto existem e se a quantidade é válida
	private String validar(Pedido pedido) {
		if (pedido.getClienteId() == null || !clienteRepository.existsById(pedido.getClienteId())) {
			return "Cliente não encontrado";
		}
		if (pedido.getProdutoId() == null || !produtoRepository.existsById(pedido.getProdutoId())) {
			return "Produto não encontrado";
		}
		if (pedido.getQuantidade() == null || pedido.getQuantidade() <= 0) {
			return "Quantidade deve ser maior que zero";
		}
		return null;
	}
}
