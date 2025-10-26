import java.util.ArrayList;
import java.util.List;

public class AppPagamentos {
    public static void main(String[] args) {
        List<AppPagamentos> pagamentos = new ArrayList<>();

        CartaoCredito cd = new CartaoCredito("A0001", 200.50, "Pagamento item 1", "1111222233334444", 2);
        PagamentoPix pix = new PagamentoPix("B0002", 35.99, "Pagamento item 2", "(11)912345678");
        PagamentoDinheiro d = new PagamentoDinheiro("C0003", 40.0, "Pagamento item 3", true);


        System.out.println("====PAGAMENTOS===");
        cd.exibirResumo();
        cd.processar();
        cd.estornar("Sem credito");
        System.out.println("\n");
        pix.exibirResumo();
        pix.processar();
        pix.estornar("Sem saldo");
        System.out.println("\n");
        d.exibirResumo();
        d.processar();
    }
}
