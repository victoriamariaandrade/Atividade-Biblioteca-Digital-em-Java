public abstract class Material implements Exibivel{

    private int codigo;
    private String titulo;
    private String anoPublicacao;
    private int quantidadeDisponivel;

    public Material(int codigo, String titulo, String anoPublicacao, int quantidadeDisponivel){
        this.codigo = codigo;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }
    
    public int getCodigo(){
        return codigo;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getAnoPublicacao(){
        return anoPublicacao;
    }

    public void setAnoPublicacao(String anoPublicacao){
        this.anoPublicacao = anoPublicacao;
    }

    public int getquantidadeDisponivel(){
        return quantidadeDisponivel;
    }

    public boolean estaDisponivel() {
        return quantidadeDisponivel > 0;
    }

    public void reduzirQuantidade() {
        if (quantidadeDisponivel <= 0) {
            throw new IllegalStateException("Material sem estoque disponível");
        }
        quantidadeDisponivel--;
    }

    public void aumentarQuantidade() {
        quantidadeDisponivel++;
    }

    public abstract String getTipoMaterial();

    @Override
    public String exibirResumo() {
        return "Código: " + codigo +
               ", Título: " + titulo +
               ", Ano: " + anoPublicacao +
               ", Disponível: " + quantidadeDisponivel +
               ", Detalhes: " + getTipoMaterial();
    }
}
