package Enums.SistemaBancario;


public class Main  {
    public static void main(String[] args) {

        ContaBancaria c1 = new ContaBancaria("012","nanda");
        ContaBancaria c2 = new ContaBancaria("011","ana");
//
        Transacao t1 = new Transacao(1168,NivelRisco.BAIXO,TipoTransacao.DEPOSITO,1);
        Transacao t2 = new Transacao(1000,NivelRisco.ALTO,TipoTransacao.DEPOSITO,2);
        Transacao t3 = new Transacao(500,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,3);
        Transacao t4 = new Transacao(100,NivelRisco.MEDIO,TipoTransacao.DEPOSITO,4);
        Transacao t5 = new Transacao(500,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,5);
        Transacao t6 = new Transacao(100,NivelRisco.BAIXO,TipoTransacao.PAGAMENTO,6);
        Transacao t7 = new Transacao(100,NivelRisco.ALTO,TipoTransacao.SAQUE,7);


        c1.depositar(t1);
        c2.depositar(t1);
        c1.depositar(t2);
        c1.tranferir(c2, t3);
        c1.depositar(t4);
        c1.tranferir(c2, t5);
        c2.depositar(t4);
        c1.pagar(t6);
        c1.sacar(t7);
        c1.AnaliseTransacoes();




    }
}
