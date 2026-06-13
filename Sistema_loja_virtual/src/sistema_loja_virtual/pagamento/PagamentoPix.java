package sistema_loja_virtual.pagamento;

public class PagamentoPix implements PagamentoStrategy{
	@Override
	public void processadorPagamento(double total) {
		System.out.println("Gerando QR Code Pix...");
        System.out.println("Aguardando pagamento de R$ " + total);
	}
}
