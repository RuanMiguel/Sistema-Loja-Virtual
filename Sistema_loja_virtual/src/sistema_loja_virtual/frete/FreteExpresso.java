package sistema_loja_virtual.frete;

import sistema_loja_virtual.model.Pedido;

public class FreteExpresso implements FreteStrategy{
	@Override
	public double calcularFrete(Pedido pedido) {
		double frete = 50;
		
		if (pedido.isEmbrulhoPresente()) {
            frete += 5;
        }
		
		return frete;
	}
}
