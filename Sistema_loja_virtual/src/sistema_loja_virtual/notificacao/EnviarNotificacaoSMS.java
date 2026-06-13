package sistema_loja_virtual.notificacao;

import sistema_loja_virtual.model.Pedido;

public class EnviarNotificacaoSMS implements EnviarNotificacaoStrategy{
	public void enviarNotificacao(Pedido pedido) {
		System.out.println("Enviando SMS para " + pedido.getTelefone());
	}
}
