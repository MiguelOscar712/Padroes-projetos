package padroescriacao.singleton;

public class Main {
    public static void main(String[] args) {

        Parametros parametros = Parametros.getInstance();

        parametros.setNomeMercado("Mercado do Bairro");
        parametros.setOperadorCaixa("Miguel");

        System.out.println("Mercado: " + parametros.getNomeMercado());
        System.out.println("Operador: " + parametros.getOperadorCaixa());
    }
}