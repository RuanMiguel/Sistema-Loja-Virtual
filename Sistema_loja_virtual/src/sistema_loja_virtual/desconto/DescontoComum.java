package sistema_loja_virtual.desconto;

import sistema_loja_virtual.model.Pedido;

public class DescontoComum implements DescontoStrategy{
	@Override
	public double calcularDesconto(Pedido pedido) {
		double desconto = 0;
		return desconto;
	}
}
