package sistema_loja_virtual.pagamento;

public class PagamentoDinheiro implements PagamentoStrategy{
	public void processadorPagamento(double total) {
        System.out.println("Aguardando pagamento de R$ " + total);
	}
}
