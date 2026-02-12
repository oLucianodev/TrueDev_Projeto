package br.com.trudev.ecommerce.service.variante;

import java.util.List;

import br.com.trudev.ecommerce.model.Produto;
import br.com.trudev.ecommerce.model.Variante;

public interface IVarianteService {
	public Variante adicionarNova(Variante nova);
	public Variante alterarDados (Variante variante);
	public List<Variante> recuperarPorProduto(Produto p);
	public  Variante recuperarPorId(Integer id);

}
