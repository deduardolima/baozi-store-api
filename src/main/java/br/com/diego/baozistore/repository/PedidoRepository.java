package br.com.diego.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.diego.baozistore.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

