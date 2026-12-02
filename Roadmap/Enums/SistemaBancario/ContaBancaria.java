package Enums.SistemaBancario;

import java.util.*;

public class ContaBancaria {
    private String numero;
    private String titular;
    private double saldo;
    private Deque<Transacao> historicoTransacao = new ArrayDeque<>();
    private Queue<Transacao> transacaoAnalise = new PriorityQueue<>(new Transacao.ComparatorTransacao());

    //adicionar senha pra integrar com o nivel de risco dps

    public ContaBancaria(String numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }


    public double getSaldo() {
        return saldo;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    //historico de trn e AQUI.
    public void AnaliseTransacoes(){
        while (!transacaoAnalise.isEmpty()) {
            System.out.println(transacaoAnalise.poll());
        }
    }



    public void depositar(Transacao TranValor){
        if (TranValor.getTipoTransacao() != TipoTransacao.DEPOSITO) throw new IllegalArgumentException("E apenas possivel realizar depositos.");
        if(TranValor.getValor() <= 0) throw new IllegalArgumentException("Erro ao depositar valor negativo.");
        saldo = saldo + TipoTransacao.DEPOSITO.taxaOperacao(TranValor.getValor());
        historicoTransacao.push(TranValor);
        transacaoAnalise.offer(TranValor);
    }
    public void sacar(Transacao Transacar){
        if (Transacar.getTipoTransacao() != TipoTransacao.SAQUE) throw new IllegalArgumentException("E apenas possivel realizar saques.");
        if(Transacar.getValor() <= 0 || Transacar.getValor() > saldo) throw new IllegalArgumentException("Erro ao sacar valor invalido.");
        saldo = saldo - Transacar.getValor();
        historicoTransacao.push(Transacar);
        transacaoAnalise.offer(Transacar);

    }
    public void tranferir(ContaBancaria destino, Transacao TranValor){
        if(TranValor.getTipoTransacao() != TipoTransacao.TRANSFERENCIA) throw new IllegalArgumentException("E apenas possivel realizar tranferencias.");
        if(destino == null || this == destino) throw new IllegalArgumentException("Erro ao Tranferir");
        if(TranValor.getValor() <= 0 || TranValor.getValor() > saldo) throw new IllegalArgumentException("Erro ao transferir valor maior/menor que o saldo.");
        saldo = saldo - TranValor.getValor();
        destino.setSaldo(destino.getSaldo() + TipoTransacao.TRANSFERENCIA.taxaOperacao(TranValor.getValor())); //tentativa de separar o saldos e n alterar o da mesma conta
        historicoTransacao.push(TranValor);
        transacaoAnalise.offer(TranValor);
    }
    public void pagar (Transacao TranValor){
        if (TranValor.getTipoTransacao() != TipoTransacao.PAGAMENTO) throw new IllegalArgumentException("E apenas possivel realizar pagamentos.");
        if(TranValor.getValor() <= 0 ||TranValor.getValor() > saldo) throw new IllegalArgumentException("Vai se foder tbm ne.");
        saldo = saldo - TranValor.getValor();
        historicoTransacao.push(TranValor);
        transacaoAnalise.offer(TranValor);
    }
}
