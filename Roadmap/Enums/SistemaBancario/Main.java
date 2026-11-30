package Enums.SistemaBancario;


public class Main  {
    public static void main(String[] args) {

//        ContaBancaria c1 = new ContaBancaria("012","nanda");
//        ContaBancaria c2 = new ContaBancaria("011","ana");
//
        Transacao t1 = new Transacao(100,NivelRisco.BAIXO,TipoTransacao.DEPOSITO,1);
        Transacao t2 = new Transacao(100,NivelRisco.ALTO,TipoTransacao.DEPOSITO,2);
        Transacao t3 = new Transacao(100,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,3);
        Transacao t4 = new Transacao(100,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,4);
//        c1.tranferir(c2,t3);
//        System.out.println(c2.getSaldo());




    }
}
