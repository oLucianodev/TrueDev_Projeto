package br.com.trudev.ecommerce.dao;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import br.com.trudev.ecommerce.model.Produto;
import br.com.trudev.ecommerce.model.Variante;

public interface VarianteDao extends CrudRepository <Variante, Integer> {
	
	public List<Variante> findByProduto(Produto p);

}
