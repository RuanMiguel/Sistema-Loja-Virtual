package sistema_loja_virtual.desconto;

import sistema_loja_virtual.model.Pedido;

public class DescontoCupomNatal10 implements DescontoStrategy{
	@Override
	public double calcularDesconto(Pedido pedido) {
         return pedido.getValorProdutos() * 0.10;
	}
}