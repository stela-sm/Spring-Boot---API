package com.produtoapi.service;
import com.produtoapi.model.Produto;
import com.produtoapi.repository.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
	
	@Autowired
	private ProdutoRepository produtoRepository;

	public List<Produto> listarTodos(){
		return produtoRepository.findAll();
	}
	
	public Produto salvar(Produto produto) {
		return produtoRepository.save(produto);
	}
	
	public void deletar(Long id) {
		produtoRepository.deleteById(id);
	}
	public Produto atualizar(long id, Produto produto) {
		if(produtoRepository.existsById(id)) {
			produto.setId(id);
			return produtoRepository.save(produto);
		}else {
			throw new RuntimeException("Produto não encontrado");
		}
	}

	public List<Produto> salvarLista(@RequestBody List<Produto> produtos){
		return produtoRepository.saveAll(produtos);
	}
	
	public Optional<Produto> findById(Long id){
		return produtoRepository.findById(id);
	}

}
