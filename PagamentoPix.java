public class PagamentoPix extends Pagamento implements Reembolsavel{
    private String chavePix;

    public PagamentoPix(String idTransacao, double valor, String descricao, String chavePix) {
        super(idTransacao, valor, descricao);
        this.chavePix = chavePix;
    }
    @Override
    public void processar(){
        System.out.println("Pix recebido");
    }
    @Override
    public void estornar(String motivo){
        System.out.println("Motivo: " + motivo);
        System.out.println("Estorno via Pix solicitado");
    }
}
