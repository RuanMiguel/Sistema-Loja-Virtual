package sistema_loja_virtual.frete;

import sistema_loja_virtual.model.Pedido;

public class FreteRetirada implements FreteStrategy{
	@Override
	public double calcularFrete(Pedido pedido) {
		double frete = 0;
		
		if (pedido.isEmbrulhoPresente()) {
            frete += 5;
        }
		
		return frete;
	}
}
