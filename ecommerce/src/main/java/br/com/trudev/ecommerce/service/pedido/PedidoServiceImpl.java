package br.com.trudev.ecommerce.service.pedido;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.trudev.ecommerce.dao.PedidoDao;
import br.com.trudev.ecommerce.dto.FaturamentoMensal;
import br.com.trudev.ecommerce.model.ItemPedido;
import br.com.trudev.ecommerce.model.Pedido;


@Component
public class PedidoServiceImpl implements IPedidoService{
	
	@Autowired
	private PedidoDao dao;

	@Override
	public Pedido criarNovoPedido(Pedido novo) {
		// TODO Auto-generated method stub
		// associando cada item ao pedido correspondente 
		novo.setStatus(1);// novo pedido 
		for(ItemPedido item: novo.getItens()) {
			item.setPedido(novo);
		}
	     // totalizando o pedidos pelos valores dos itens + regra de desconto
		double total = 0.0;
		double desconto = 0.0;
		for(ItemPedido item: novo.getItens()) {
			total += item.getValorTotal();
		}
		novo.setValorBruto(total);
		if (total >= 30 ) {
			desconto = total * 0.10;
		}
		total -= desconto;
		
		novo.setDesconto(desconto);
		novo.setValorTotal(total);
		return dao.save(novo);
	}

	@Override
	public Pedido alterarDados(Pedido pedido) {
		// TODO Auto-generated method stub
		return dao.save(pedido);
	}

	@Override
	public List<Pedido> recuperarTodos() {
		// TODO Auto-generated method stub
		return (List<Pedido>) dao.findAll();
	}

	@Override
	public Pedido recuperarPeloNumero(Integer numPedido) {
		// TODO Auto-generated method stub
		return dao.findById(numPedido).orElse(null);
	}

	@Override
	public List<Pedido> recuperarPorStartus(Integer status) {
		// TODO Auto-generated method stub
		return dao.findAllByStatus(status);
	}

	@Override
	public List<FaturamentoMensal> recuperarFaturamneto(Integer ano) {
		// TODO Auto-generated method stub
		return dao.recuperarFaturamento(ano);
	}

}
