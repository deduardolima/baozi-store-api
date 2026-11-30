package br.com.diego.baozistore.repository;

import br.com.diego.baozistore.model.Cliente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
