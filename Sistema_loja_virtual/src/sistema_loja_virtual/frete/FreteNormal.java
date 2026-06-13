package sistema_loja_virtual.frete;

import sistema_loja_virtual.model.Pedido;

public class FreteNormal implements FreteStrategy{
	@Override
	public double calcularFrete(Pedido pedido) {
		double frete = 20;
		
		if (pedido.isEmbrulhoPresente()) {
            frete += 5;
        }
		
		return frete;
	}
}
