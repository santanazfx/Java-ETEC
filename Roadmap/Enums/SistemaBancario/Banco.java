package Enums.SistemaBancario;


import java.util.Scanner;
import java.util.*;


public class Banco {
    Scanner sc = new Scanner(System.in);
    private Deque<Transacao> historicoTransacao = new ArrayDeque<>();
    private Deque<Transacao> historicoTransacaoConta = new ArrayDeque<>();
    private Queue<Transacao> transacaoAnalise = new PriorityQueue<>(new Transacao.ComparatorTransacao());



    public void Autentica(Transacao transacao, ContaBancaria conta){
        if (transacao.getNivelRisco() == NivelRisco.ALTO || transacao.getNivelRisco() == NivelRisco.MEDIO && transacao.getValor() >= 2500) {
            System.out.print(transacao.getNivelRisco().verificaManual() + "\nInsira a senha:");
            String senhaDigitada = sc.nextLine();
            if (!conta.validarSenha(senhaDigitada)) throw new IllegalArgumentException("Erro, senha incorreta.");
        }
    }

    public void TransacaoAnalise(Transacao transacao) { //metodo pra inserir a transacao na lista
        transacaoAnalise.offer(transacao);
    }


    public void AdicionarHistoricoTran(Transacao transacao){ // metodo pra adicionar/exibir as transacoes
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
                historicoTransacaoConta.push(transacao);
                if (historicoTransacaoConta.size() >= 10) break;
            }
        }
        return historicoTransacaoConta;
    }


    //historico de trn e AQUI.
    public void AnaliseTransacoes(ContaBancaria conta){ //metodo pra exibir as Analises
        while (!transacaoAnalise.isEmpty()){
            System.out.println(transacaoAnalise.poll());
        }
    }


}
