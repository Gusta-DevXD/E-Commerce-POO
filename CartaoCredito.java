public class CartaoCredito extends Pagamento implements Reembolsavel{
    private String numeroCartao;
    private int parcelas;

    public CartaoCredito(String idTransacao, double valor, String descricao, String numeroCartao, int parcelas) {
        super(idTransacao, valor, descricao);
        this.numeroCartao = numeroCartao;
        this.parcelas = parcelas;
    }
    @Override
    public void processar(){
        System.out.println("Pagamento no cartão processado");
    }
    @Override
    public void estornar(String motivo){
        System.out.println("Motivo: " + motivo);
        System.out.println("Estorno solicitado");
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }
}
