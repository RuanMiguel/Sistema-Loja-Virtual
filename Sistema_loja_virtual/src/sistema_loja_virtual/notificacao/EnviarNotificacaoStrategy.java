package sistema_loja_virtual.notificacao;

import sistema_loja_virtual.model.Pedido;

public interface EnviarNotificacaoStrategy {
	void enviarNotificacoes(Pedido pedido);
}
