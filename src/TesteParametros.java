package padroescriacao.singleton;

public class TesteParametros {

    public static void main(String[] args) {

        System.out.println("Caixa de Teste 1: Instância única");
        Parametros p1 = Parametros.getInstance();
        Parametros p2 = Parametros.getInstance();

        System.out.println("Instância 1: " + p1);
        System.out.println("Instância 2: " + p2);
        System.out.println("Esperado: Mesma referência\n");


        System.out.println("Caixa de Teste 2: Nome do mercado");
        p1.setNomeMercado("Mercado do Bairro");
        System.out.println("Obtido: " + p2.getNomeMercado());
        System.out.println("Esperado: Mercado do Bairro\n");


        System.out.println("Caixa de Teste 3: Operador do caixa");
        p1.setOperadorCaixa("Miguel");
        System.out.println("Obtido: " + p2.getOperadorCaixa());
        System.out.println("Esperado: Miguel\n");


        System.out.println("Caixa de Teste 4: Alteração global");
        p2.setOperadorCaixa("Matheus");
        System.out.println("Obtido: " + p1.getOperadorCaixa());
        System.out.println("Esperado: Matheus\n");
    }
}