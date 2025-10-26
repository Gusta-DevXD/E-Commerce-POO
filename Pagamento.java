abstract class Pagamento {
    protected String idTransacao;
    protected double valor;
    protected String descricao;

    public Pagamento(String idTransacao, double valor, String descricao) {
        this.idTransacao = idTransacao;
        this.valor = valor;
        this.descricao = descricao;
    }
    public void exibirResumo(){
        System.out.println("ID: "+this.idTransacao);
        System.out.println("Valor: "+this.valor);
        System.out.println("Descricao: "+this.descricao);
    }
    public void processar(){
        System.out.println("Pagamento aprovado");
    }

    public String getIdTransacao() {
        return idTransacao;
    }

    public void setIdTransacao(String idTransacao) {
        this.idTransacao = idTransacao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
