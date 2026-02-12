package br.com.trudev.ecommerce.service.pedido;

import java.util.List;

import br.com.trudev.ecommerce.dto.FaturamentoMensal;
import br.com.trudev.ecommerce.model.Pedido;

public interface IPedidoService {
	
	public Pedido criarNovoPedido(Pedido novo);
	public Pedido alterarDados(Pedido pedido);
	public List<Pedido> recuperarTodos();
	public Pedido recuperarPeloNumero(Integer numPedido);
	public List<Pedido> recuperarPorStartus(Integer status);
	public List<FaturamentoMensal> recuperarFaturamneto(Integer ano);
	

}
