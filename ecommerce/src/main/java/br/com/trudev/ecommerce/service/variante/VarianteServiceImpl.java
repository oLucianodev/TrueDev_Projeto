package br.com.trudev.ecommerce.service.variante;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.trudev.ecommerce.dao.VarianteDao;
import br.com.trudev.ecommerce.model.Produto;
import br.com.trudev.ecommerce.model.Variante;


@Component
public class VarianteServiceImpl implements IVarianteService{
	

	
	@Autowired
	private VarianteDao dao;
	@Override
	public Variante adicionarNova(Variante nova) {
		// TODO Auto-generated method stub
		return dao.save(nova);
	}

	@Override
	public Variante alterarDados(Variante variante) {
		// TODO Auto-generated method stub
		return dao.save(variante);
	}

	@Override
	public List<Variante> recuperarPorProduto(Produto p) {
		// TODO Auto-generated method stub
		return dao.findByProduto(p);
	}

	@Override
	public Variante recuperarPorId(Integer id) {
		// TODO Auto-generated method stub
		return dao.findById(id).orElse(null);
	}
	

}
