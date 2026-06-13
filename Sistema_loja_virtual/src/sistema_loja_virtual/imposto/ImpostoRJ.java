package sistema_loja_virtual.imposto;

import sistema_loja_virtual.model.Pedido;

public class ImpostoRJ implements ImpostoStrategy{
	public double calcularImposto(Pedido pedido) {
		return pedido.getValorProdutos() * 0.15;
	}
}
