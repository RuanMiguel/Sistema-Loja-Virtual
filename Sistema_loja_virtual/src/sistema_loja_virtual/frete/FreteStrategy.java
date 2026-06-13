package sistema_loja_virtual.frete;

import sistema_loja_virtual.model.Pedido;

public interface FreteStrategy {
	double calcularFrete(Pedido pedido);
}
