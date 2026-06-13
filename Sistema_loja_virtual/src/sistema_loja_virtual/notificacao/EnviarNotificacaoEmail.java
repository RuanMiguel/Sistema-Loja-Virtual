package sistema_loja_virtual.notificacao;

import sistema_loja_virtual.model.Pedido;

public class EnviarNotificacaoEmail implements EnviarNotificacaoStrategy{
	public void enviarNotificacoes(Pedido pedido) {
		System.out.println("Enviando email para " + pedido.getEmail());
	}
}
