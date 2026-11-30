package br.com.diego.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.diego.baozistore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
