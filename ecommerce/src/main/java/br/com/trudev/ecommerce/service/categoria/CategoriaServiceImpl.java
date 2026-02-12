package br.com.trudev.ecommerce.service.categoria;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.trudev.ecommerce.dao.CategoriaDAO;
import br.com.trudev.ecommerce.model.Categoria;

@Component
public class CategoriaServiceImpl implements ICategoriaService {
	
	@Autowired
	private CategoriaDAO dao;

	@Override
	public Categoria criarCategoria(Categoria novo) {
		// TODO Auto-generated method stub
		return dao.save(novo);
	}

	@Override
	public Categoria alterar(Categoria categoria) {
		// TODO Auto-generated method stub
		return dao.save(categoria);
	}

	@Override
	public void apagarCategoria(Integer id) {
		// TODO Auto-generated method stub
		 dao.deleteById(id);
	}

	@Override
	public List<Categoria>  listarTudo() {
		// TODO Auto-generated method stub
		return dao.findAllByOrderByNomeAsc();
	}

}
