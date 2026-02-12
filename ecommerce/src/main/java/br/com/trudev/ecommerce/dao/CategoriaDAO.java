package br.com.trudev.ecommerce.dao;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import br.com.trudev.ecommerce.model.Categoria;

public interface CategoriaDAO extends CrudRepository <Categoria, Integer> {
	
	public List<Categoria> findAllByOrderByNomeAsc();
	
	
	

}
