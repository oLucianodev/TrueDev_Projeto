package br.com.trudev.ecommerce.dao;

import org.springframework.data.repository.CrudRepository;

import br.com.trudev.ecommerce.model.Cliente;

public interface ClienteDAO extends CrudRepository <Cliente, Integer> {
	
	public Cliente findByTelefone(String telefone);

}
