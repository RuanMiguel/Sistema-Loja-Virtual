package sistema_loja_virtual.desconto;

import sistema_loja_virtual.model.Pedido;

public class DescontoCupomAniversario implements DescontoStrategy{
	@Override
	public double calcularDesconto(Pedido pedido) {
        return pedido.getValorProdutos() * 0.05;
	}
}
