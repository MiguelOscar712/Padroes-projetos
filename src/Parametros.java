package padroescriacao.singleton;

public class Parametros {

    private Parametros() {}

    private static Parametros instance = new Parametros();

    public static Parametros getInstance() {
        return instance;
    }

    private String nomeMercado;
    private String operadorCaixa;

    public String getNomeMercado() {
        return nomeMercado;
    }

    public void setNomeMercado(String nomeMercado) {
        this.nomeMercado = nomeMercado;
    }

    public String getOperadorCaixa() {
        return operadorCaixa;
    }

    public void setOperadorCaixa(String operadorCaixa) {
        this.operadorCaixa = operadorCaixa;
    }
}