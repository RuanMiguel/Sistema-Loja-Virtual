package sistema_loja_virtual.pagamento;

public class PagamentoBoleto implements PagamentoStrategy{
	@Override
	public void processadorPagamento(double total) {
		System.out.println("Gerando boleto...");
        System.out.println("Boleto no valor de R$ " + total);
	}
}
