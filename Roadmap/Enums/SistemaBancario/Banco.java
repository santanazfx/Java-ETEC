package Enums.SistemaBancario;


import java.util.*;


public class Banco {
    private Deque<Transacao> historicoTransacao = new ArrayDeque<>();
    private Deque<Transacao> historicoTransacaoConta = new ArrayDeque<>();
    private Queue<Transacao> transacaoAnalise = new PriorityQueue<>(new Transacao.ComparatorTransacao());



    public void TransacaoAnalise(Transacao transacao) { //metodo pra inserir a transacao na lista
        transacaoAnalise.offer(transacao);
    }


    public void HistoricoTran(Transacao transacao){ // metodo pra adicionar/exibir as transacoes
        historicoTransacao.push(transacao);
    }


    public Deque<Transacao> HistoricoTran(){
        return historicoTransacao;
    }

    public Deque<Transacao> HistoricoTranConta(ContaBancaria conta){
        Iterator<Transacao> iterator = historicoTransacao.iterator();
        while (iterator.hasNext()){
            Transacao transacao = iterator.next();
            if (transacao.getOrigem() == conta || transacao.getDestino() == conta) {
                historicoTransacaoConta.push(iterator.next());
                if (historicoTransacaoConta.size() >= 10) break;
            }
        }
            return historicoTransacaoConta;
    }


    //historico de trn e AQUI.
    public void AnaliseTransacoes(ContaBancaria conta){ //metodo pra exibir as Analises
        while (transacaoAnalise.isEmpty()){
            System.out.println(transacaoAnalise.poll());
        }
    }


}
