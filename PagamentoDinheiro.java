public class PagamentoDinheiro extends Pagamento{
    private boolean recebidoBalcao;

    public PagamentoDinheiro(String idTransacao, double valor, String descricao, boolean recebidoBalcao) {
        super(idTransacao, valor, descricao);
        this.recebidoBalcao = recebidoBalcao;
    }
    @Override
    public void processar(){
        System.out.println("Pagamento em dinheiro recebido: " + this.recebidoBalcao);
    }

    public boolean isRecebidoBalcao() {
        return recebidoBalcao;
    }

    public void setRecebidoBalcao(boolean recebidoBalcao) {
        this.recebidoBalcao = recebidoBalcao;
    }
}
