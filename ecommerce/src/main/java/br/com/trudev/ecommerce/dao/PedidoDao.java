package br.com.trudev.ecommerce.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import br.com.trudev.ecommerce.dto.FaturamentoMensal;
import br.com.trudev.ecommerce.model.Pedido;

public interface PedidoDao extends CrudRepository<Pedido, Integer> {
	
	public List<Pedido> findAllByStatus(Integer status);

	
	
	// query para recuperar faturamneto
	@Query(" SELECT new"  
		   + " br.com.trudev.ecommerce.dto.FaturamentoMensal(MONTH(p.dataPedido),SUM(p.valorTotal))"
		   + " FROM Pedido p"
		   + " WHERE YEAR(p.dataPedido) = :ano"
		   + " GROUP BY MONTH(p.dataPedido)")
	public 	List<FaturamentoMensal> recuperarFaturamento(@Param("ano") Integer ano);

}
