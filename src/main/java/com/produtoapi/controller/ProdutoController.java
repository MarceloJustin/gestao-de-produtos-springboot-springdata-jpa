package com.produtoapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.produtoapi.model.Produto;
import com.produtoapi.repository.ProdutoRepository;
import com.produtoapi.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

	private final ProdutoRepository produtoRepository;
	@Autowired
	private ProdutoService produtoService;

	ProdutoController(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	@GetMapping
	public List<Produto> listarTodos() {
		return produtoService.listarTodos();
	}

	@PostMapping
	public Produto salvar(@RequestBody Produto produto) {
		return produtoService.salvar(produto);
	}

	@PutMapping("/{id}")
	public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
		return produtoService.atualizar(id, produto);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		produtoService.deletar(id);
	}

	@GetMapping("/{id}")
	public Optional<Produto> findById(@PathVariable Long id) {
		return produtoService.findById(id);
	}

	@PostMapping("/salvarLista")
	public List<Produto> salvarLista(@RequestBody List<Produto> produtos) {
		return produtoService.salvarLista(produtos);
	}

	// EndPoints de busca por nome
	@GetMapping("/buscarPorNome")
	public List<Produto> buscarPorNome(@RequestParam String valor) {
		return produtoService.findByNome(valor);
	}

	@GetMapping("/buscarPorNomeContendo")
	public List<Produto> buscarPorNomeContendo(@RequestParam String valor) {
		return produtoService.findByNomeContaining(valor);
	}

	@GetMapping("/buscarPorNomeEStatus")
	public List<Produto> buscarPorNomeEStatus(@RequestParam String nome, String status) {
		return produtoService.findByNomeAndStatus(nome, status);
	}

	@GetMapping("/buscarPorNomeComecandoCom")
	public List<Produto> buscarPorNomeComecandoCom(@RequestParam String valor) {
		return produtoService.findByNomeStartingWith(valor);
	}

	@GetMapping("/buscarPorNomeTerminandoCom")
	public List<Produto> buscarPorNomeTerminandoCom(@RequestParam String valor) {
		return produtoService.findByNomeEndingWith(valor);
	}

	// EndPoints de busca por preco
	@GetMapping("/buscarPorPreco")
	public List<Produto> buscaPorPreco(@RequestParam Double valor) {
		return produtoService.findByPreco(valor);
	}

	@GetMapping("/buscarPorPrecoMaiorQue")
	public List<Produto> buscaPorPrecoMaiorQue(@RequestParam Double valor) {
		return produtoService.findByPrecoGreaterThan(valor);
	}

	@GetMapping("/buscarPorPrecoMenorQue")
	public List<Produto> buscaPorPrecoMenorQue(@RequestParam Double valor) {
		return produtoService.findByPrecoLessThan(valor);
	}

	@GetMapping("/buscarPorPrecoTotal")
	public Double buscarTotalPreco() {
		return produtoService.findTotalPreco();
	}

	// Endpoints de busca por quantidade
	@GetMapping("/buscarPorQuantidade")
	public List<Produto> buscaPorQuantidade(@RequestParam Integer valor) {
		return produtoService.findByQuantidade(valor);
	}

	@GetMapping("/buscarPorQuantidadeMaiorQue")
	public List<Produto> buscaPorQuantidadeMaiorQue(@RequestParam Integer valor) {
		return produtoService.findByQuantidadeGreaterThan(valor);
	}

	@GetMapping("/buscarPorQuantidadeMenorQue")
	public List<Produto> buscaPorQuantidadeMenorQue(@RequestParam Integer valor) {
		return produtoService.findByQuantidadeLessThan(valor);
	}

	// Endpoints de busca por preco e status
	@GetMapping("/buscarPorStatus")
	public List<Produto> buscaPorStatus(@RequestParam(required = false) String valor) {
		return produtoService.findByStatus(valor);
	}

	@GetMapping("/buscarPorStatusNulos")
	public List<Produto> buscaPorStatusIsNull() {
		return produtoService.findByStatusIsNull();
	}

	@GetMapping("/buscarPorPrecoEStatus")
	public List<Produto> buscaPorPorPrecoEStatus(@RequestParam Double preco, @RequestParam String status) {
		return produtoService.findByPrecoAndStatus(preco, status);
	}
	
	@GetMapping("/contarTotalDeProdutos")
	public Long count() {
		return produtoService.count();
	}
	
	@GetMapping("/buscarPorStatusPadrao")
	public List<Produto> buscarPorStatusPadrao(@RequestParam(defaultValue="Disponível") String valor) {
		return produtoService.findByStatus(valor);
	}
}