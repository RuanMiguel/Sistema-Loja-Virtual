package sistema_loja_virtual.imposto;

import sistema_loja_virtual.model.Pedido;

public interface ImpostoStrategy {
	double calcularImposto(Pedido pedido);
}
