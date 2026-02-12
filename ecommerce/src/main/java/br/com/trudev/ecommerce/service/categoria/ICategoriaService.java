package br.com.trudev.ecommerce.service.categoria;

import java.util.List;

import br.com.trudev.ecommerce.model.Categoria;

public interface ICategoriaService {
	
	
	public Categoria criarCategoria(Categoria novo);
	public Categoria alterar(Categoria categoria);
	public void apagarCategoria(Integer id);
	public List<Categoria> listarTudo();

}