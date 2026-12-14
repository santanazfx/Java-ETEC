package Enums.SistemaBancario;


public class Main  {
    public static void main(String[] args) {

        Banco santander = new Banco();

        ContaBancaria c1 = new ContaBancaria(12,"nanda","1234", santander);
        ContaBancaria c2 = new ContaBancaria(11,"ana", "4321", santander);
//
        Transacao t1 = new Transacao(10000,NivelRisco.BAIXO,TipoTransacao.DEPOSITO,2);
        Transacao t2 = new Transacao(250,NivelRisco.MEDIO,TipoTransacao.TRANSFERENCIA,c2,c1,3);
        Transacao t3 = new Transacao(1000,NivelRisco.BAIXO,TipoTransacao.DEPOSITO,1);


        try {
            santander.adicionarConta(c1);
            santander.adicionarConta(c2);

            c2.depositar(t1);
            c2.tranferir(t2);
            c2.depositar(t3); // origem bate com a trn.
//        c1.depositar(t4);
//        c1.tranferir(t5);
//        c2.depositar(t2);
//        c1.pagar(t6);
//        c1.sacar(t7);

            System.out.println("===========");
            System.out.println(santander.buscarContas(12));
            System.out.println("===========");


        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }



    }
}