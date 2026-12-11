package Enums.SistemaBancario;


public class Main  {
    public static void main(String[] args) {

        Banco banco = new Banco();

        ContaBancaria c1 = new ContaBancaria("012","nanda","1234", banco);
        ContaBancaria c2 = new ContaBancaria("011","ana", "4321", banco);
//
        Transacao t1 = new Transacao(10000,NivelRisco.BAIXO,TipoTransacao.DEPOSITO,2);
        Transacao t2 = new Transacao(2500,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,c2,c1,3);
        Transacao t3 = new Transacao(1000,NivelRisco.BAIXO,TipoTransacao.DEPOSITO,1);
//        Transacao t4 = new Transacao(100,NivelRisco.MEDIO,TipoTransacao.DEPOSITO,4);
//        Transacao t5 = new Transacao(500,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,c1,c2,5);
//        Transacao t6 = new Transacao(100,NivelRisco.BAIXO,TipoTransacao.PAGAMENTO,6);
//        Transacao t7 = new Transacao(100,NivelRisco.ALTO,TipoTransacao.SAQUE,7);

        try {


            c2.depositar(t1);
            c2.tranferir(t2);
//        c1.depositar(t1);
            c2.depositar(t3); // origem bate com a trnas.
//        c1.depositar(t4);
//        c1.tranferir(t5);
//        c2.depositar(t2);
//        c1.pagar(t6);
//        c1.sacar(t7);


            System.out.println("===========");
            System.out.println(banco.HistoricoTranConta(c2));
            System.out.println("===========");
            banco.AnaliseTransacoes(c2);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }



    }
}