package sistema_loja_virtual;

import java.util.ArrayList;
import java.util.List;

import sistema_loja_virtual.desconto.*;
import sistema_loja_virtual.frete.*;
import sistema_loja_virtual.imposto.*;
import sistema_loja_virtual.model.Pedido;
import sistema_loja_virtual.pagamento.*;
import sistema_loja_virtual.notificacao.*;

public void processar(Pedido pedido) {

    // DESCONTOS
    List<DescontoStrategy> descontos = new ArrayList<>();

    if (pedido.getTipoCliente().equals("VIP")) {
        descontos.add(new DescontoVip());
    }

    if (pedido.getTipoCliente().equals("FUNCIONARIO")) {
        descontos.add(new DescontoFuncionario());
    }

    if (pedido.getTipoCliente().equals("COMUM")) {
        descontos.add(new DescontoComum());
    }

    if (pedido.getCupom() != null) {

        if (pedido.getCupom().equals("NATAL10")) {
            descontos.add(new DescontoCupomNatal10());
        }

        if (pedido.getCupom().equals("BLACKFRIDAY")) {
            descontos.add(new DescontoCupomBlackFriday());
        }

        if (pedido.getCupom().equals("ANIVERSARIO")) {
            descontos.add(new DescontoCupomAniversario());
        }

        if (pedido.getCupom().equals("MES DAS MAES")) {
            descontos.add(new DescontoCupomMaes());
        }
    }

    double descontoTotal = 0;

    for (DescontoStrategy desconto : descontos) {
        descontoTotal += desconto.calcularDesconto(pedido);
    }

    // IMPOSTO
    ImpostoStrategy imposto = null;

    if (pedido.getEstado().equals("SP")) {
        imposto = new ImpostoSP();
    } else if (pedido.getEstado().equals("RJ")) {
        imposto = new ImpostoRJ();
    } else if (pedido.getEstado().equals("MG")) {
        imposto = new ImpostoMG();
    }

    double valorImposto = imposto.calcularImposto(pedido);

    // FRETE
    FreteStrategy frete = null;

    if (pedido.getTipoFrete().equals("NORMAL")) {
        frete = new FreteNormal();
    } else if (pedido.getTipoFrete().equals("EXPRESSO")) {
        frete = new FreteExpresso();
    } else {
        frete = new FreteRetirada();
    }

    double valorFrete = frete.calcularFrete(pedido);

    // TOTAL
    double total = pedido.getValorProdutos()
                - descontoTotal
                + valorImposto
                + valorFrete;

    // PAGAMENTO
    PagamentoStrategy pagamento = null;

    if (pedido.getFormaPagamento().equals("PIX")) {
        pagamento = new PagamentoPix();
    } else if (pedido.getFormaPagamento().equals("CARTAO")) {
        pagamento = new PagamentoCartao();
    } else if (pedido.getFormaPagamento().equals("BOLETO")) {
        pagamento = new PagamentoBoleto();
    } else {
        pagamento = new PagamentoDinheiro();
    }

    pagamento.processadorPagamento(total);

    // NOTIFICAÇÕES
    EnviarNotificacaoStrategy email = new EnviarNotificacaoEmail();
    email.enviarNotificacoes(pedido);

    if (pedido.getTelefone() != null) 
    	EnviarNotificacaoStrategy sms = new EnviarNotificacaoSMS();
        sms.enviarNotificacoes(pedido);

        EnviarNotificacaoStrategy whatsapp = new EnviarNotificacaoWhatsapp();
        whatsapp.enviarNotificacoes(pedido);
    }

    System.out.println("Pedido processado com sucesso!");
}
}