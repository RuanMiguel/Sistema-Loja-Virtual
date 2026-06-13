package sistema_loja_virtual.notificacao;

import sistema_loja_virtual.model.Pedido;

public class EnviarNotificacaoWhatsapp implements EnviarNotificacaoStrategy{
	public void enviarNotificacoes(Pedido pedido) {
		System.out.println("Enviando mensagem no WhatsApp para " + pedido.getTelefone());
	}
}
