package Enums.SistemaBancario;


public enum NivelRisco {

    BAIXO(0){
        @Override
        String verificaManual() {
            return "Veficacao nao Necessaria"; //passa idependente do valor
        }
    },
    MEDIO(1){
        @Override
        String verificaManual() {
            return "Alto valor. Verificacao necessaria"; // adicionar verificacao de valor for alto
        }
    },
    ALTO(2){
        @Override
        String verificaManual() {
            return "Necessario Verificacao"; //idependente de valor vai pedir verif.
        }
    };

    private final Integer valoRisco;

    public Integer getValoRisco() {
        return valoRisco;
    }

    NivelRisco(Integer valorRisco) {
        this.valoRisco = valorRisco;
    }

    abstract String verificaManual();

}

