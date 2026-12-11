package Enums.SistemaBancario;

import java.util.*;


public class Transacao {
    private double valor;
    private NivelRisco nivelRisco;
    private TipoTransacao tipoTransacao;
    private ContaBancaria origem;
    private ContaBancaria destino;
    private long identificador;
    private Date date = new Date();



    public Transacao(double valor, NivelRisco nivelRisco, TipoTransacao tipoTransacao, ContaBancaria origem, ContaBancaria destino , long identificador) {
        this.valor = valor;
        this.nivelRisco = nivelRisco;
        this.tipoTransacao = tipoTransacao;
        this.identificador = identificador;
        this.destino = destino;
        this.origem = origem;

    }

    public Transacao(double valor, NivelRisco nivelRisco, TipoTransacao tipoTransacao, long identificador) {
        this.valor = valor;
        this.nivelRisco = nivelRisco;
        this.tipoTransacao = tipoTransacao;
        this.identificador = identificador;

    }

    public ContaBancaria getOrigem() {
        return origem;
    }

    public ContaBancaria getDestino() {
        return destino;
    }

    public void setOrigem(ContaBancaria origem) {
        this.origem = origem;
    }

    public void setDestino(ContaBancaria destino) {
        this.destino = destino;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public NivelRisco getNivelRisco() {
        return nivelRisco;
    }

    public void setNivelRisco(NivelRisco nivelRisco) {
        this.nivelRisco = nivelRisco;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public void setTipoTransacao(TipoTransacao tipoTransacao) {
        this.tipoTransacao = tipoTransacao;
    }

    public long getIdentificador() {
        return identificador;
    }

    public void setIdentificador(long identificador) {
        this.identificador = identificador;
    }



    static class ComparatorTransacao implements Comparator<Transacao>{
       @Override
       public int compare(Transacao o1, Transacao o2) {
           if (o1.nivelRisco == o2.nivelRisco) {
               return o1.date.compareTo(o2.date); //retornar as tran por nivel e data
           }
           return o2.nivelRisco.getValoRisco().compareTo(o1.nivelRisco.getValoRisco());
       }
   }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transacao transacao = (Transacao) o;
        return Double.compare(valor, transacao.valor) == 0 && identificador == transacao.identificador && nivelRisco == transacao.nivelRisco && tipoTransacao == transacao.tipoTransacao && Objects.equals(origem, transacao.origem) && Objects.equals(destino, transacao.destino) && Objects.equals(date, transacao.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, nivelRisco, tipoTransacao, origem, destino, identificador, date);
    }

    @Override
    public String toString() {
        return "Transacao{" +
                "valor=" + valor +
                ", nivelRisco=" + nivelRisco +
                ", tipoTransacao=" + tipoTransacao +
                ", identificador=" + identificador +
                ", date=" + date +
                '}';
    }
}
