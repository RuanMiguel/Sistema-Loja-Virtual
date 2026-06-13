package sistema_loja_virtual.desconto;

import sistema_loja_virtual.model.Pedido;

public interface DescontoStrategy {
	double calcularDesconto(Pedido pedido);
}
