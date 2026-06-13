package sistema_loja_virtual.pagamento;

public class PagamentoCartao implements PagamentoStrategy{
	@Override
	public void processadorPagamento(double total) {
		System.out.println("Validando cartão...");
        System.out.println("Cobrando R$ " + total + " no cartão.");
	}
}
