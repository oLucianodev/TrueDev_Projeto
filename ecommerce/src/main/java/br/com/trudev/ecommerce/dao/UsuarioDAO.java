package br.com.trudev.ecommerce.dao;

import org.springframework.data.repository.CrudRepository;

import br.com.trudev.ecommerce.model.Usuario;

public interface UsuarioDAO extends CrudRepository<Usuario, Integer > {
	public Usuario findByLogin(String login);

}
