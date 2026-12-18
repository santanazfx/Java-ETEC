package Colection.Exemplos;

import java.util.*;

public class GenericEX {


     public static void main(String[] args) {

    BolsaNinja<Object> bolsaNinja = new BolsaNinja<>();
    bolsaNinja.adicionarF(new Kunai("explosiva",3));
    bolsaNinja.adicionarF(new Pergaminho("explosivo",3, true));

    bolsaNinja.mostrarFerramenta();

    }


    static class BolsaNinja<T> {
        private List<T> itens = new ArrayList<>(); //Recomendado usar T pra reconhecimento


        public void adicionarF(T iten){
            itens.add(iten);
        }

        public void mostrarFerramenta(){
            for (T iten : itens){
                System.out.println(iten);
            }
        }

    }


    static class Kunai {
        private String tipo;
        private int Quantidade;

        public Kunai(String tipo, int quantidade) {
            this.tipo = tipo;
            Quantidade = quantidade;
        }

        public int getQuantidade() {
            return Quantidade;
        }

        public void setQuantidade(int quantidade) {
            Quantidade = quantidade;
        }

        public String getTipo() {
            return tipo;
        }

        public void setTipo(String tipo) {
            this.tipo = tipo;
        }

        @Override
        public String toString() {
            return "Kunai{" +
                    "tipo='" + tipo + '\'' +
                    ", Quantidade=" + Quantidade +
                    '}';
        }
    }
    static class Pergaminho{
        private String Jutsu;
        private int Quantidade;
        private Boolean Ativo;

        public Pergaminho(String jutsu, int quantidade, Boolean ativo) {
            Jutsu = jutsu;
            Quantidade = quantidade;
            Ativo = ativo;
        }

        public String getJutsu() {
            return Jutsu;
        }

        public void setJutsu(String jutsu) {
            Jutsu = jutsu;
        }

        public int getQuantidade() {
            return Quantidade;
        }

        public void setQuantidade(int quantidade) {
            Quantidade = quantidade;
        }

        public Boolean getAtivo() {
            return Ativo;
        }

        public void setAtivo(Boolean ativo) {
            Ativo = ativo;
        }

        @Override
        public String toString() {
            return "Pergaminho{" +
                    "Jutsu='" + Jutsu + '\'' +
                    ", Quantidade=" + Quantidade +
                    ", Ativo=" + Ativo +
                    '}';
        }
    }
}
