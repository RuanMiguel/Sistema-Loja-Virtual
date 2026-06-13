package sistema_loja_virtual.desconto;

import sistema_loja_virtual.model.Pedido;

public class DescontoFuncionario implements DescontoStrategy{
	@Override
	public double calcularDesconto(Pedido pedido){
		double desconto = pedido.getValorProdutos() * 0.30;
		return desconto;
	}
}
