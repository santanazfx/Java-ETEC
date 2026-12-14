package Enums.SistemaBancario;

public class ContaBancaria {
    private long numero;
    private String titular;
    private double saldo;
    private Banco banco;
    private String senha;

    //adicionar senha pra integrar com o nivel de risco dps

    public ContaBancaria(long numero, String titular, String senha, Banco banco) {
        this.numero = numero;
        this.titular = titular;
        this.senha = senha;
        this.banco = banco;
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

    public long getNumero() {
        return numero;
    }

    public void setNumero(long numero) {
        this.numero = numero;
    }

    public boolean validarSenha(String senhaDigitada) {
        return senha.equals(senhaDigitada);
    }

    public void depositar(Transacao transacao){
        if (transacao.getTipoTransacao() != TipoTransacao.DEPOSITO) throw new IllegalArgumentException("E apenas possivel realizar depositos.");
        if(transacao.getValor() <= 0) throw new IllegalArgumentException("Erro ao depositar valor negativo.");
        banco.Autentica(transacao, this);
        setSaldo(saldo + transacao.getValor());
        banco.AdicionarHistoricoTran(transacao);
        banco.TransacaoAnalise(transacao);
    }
    public void sacar(Transacao transacao){
        if (transacao.getTipoTransacao() != TipoTransacao.SAQUE) throw new IllegalArgumentException("E apenas possivel realizar saques.");
        if(transacao.getValor() <= 0 || transacao.getValor() > saldo) throw new IllegalArgumentException("Erro ao sacar valor invalido.");
        banco.Autentica(transacao, this);
        setSaldo(saldo - transacao.getValor());
        banco.AdicionarHistoricoTran(transacao);
        banco.TransacaoAnalise(transacao);
    }

    public void tranferir(Transacao transacao){
        if(transacao.getTipoTransacao() != TipoTransacao.TRANSFERENCIA) throw new IllegalArgumentException("E apenas possivel realizar tranferencias.");
        if (transacao.getOrigem() != this) throw new IllegalArgumentException("Erro ao Tranferir, origem diferente da informada.");
        if(transacao.getDestino() == transacao.getOrigem() || transacao.getValor() <= 0 || transacao.getValor() > saldo || transacao.getDestino() == null
                || transacao.getOrigem() == null) throw new IllegalArgumentException("Erro ao Tranferir");
        banco.Autentica(transacao, this);
        transacao.getOrigem().setSaldo(saldo - transacao.getValor());
        transacao.getDestino().setSaldo(transacao.getDestino().getSaldo() + TipoTransacao.TRANSFERENCIA.taxaOperacao(transacao.getValor()));
        banco.AdicionarHistoricoTran(transacao);
        banco.TransacaoAnalise(transacao);
    }

    public void pagar (Transacao transacao){
        if (transacao.getTipoTransacao() != TipoTransacao.PAGAMENTO) throw new IllegalArgumentException("E apenas possivel realizar pagamentos.");
        if(transacao.getValor() <= 0 ||transacao.getValor() > saldo) throw new IllegalArgumentException("Vai se foder tbm ne.");
        banco.Autentica(transacao, this);
        setSaldo(saldo - TipoTransacao.PAGAMENTO.taxaOperacao(transacao.getValor()));
        banco.AdicionarHistoricoTran(transacao);
        banco.TransacaoAnalise(transacao); //tem que pegar o objeto conta bancaria pra adicionar e n ser global
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "numero=" + numero +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", senha='" + senha + '\'' +
                '}';
    }
}