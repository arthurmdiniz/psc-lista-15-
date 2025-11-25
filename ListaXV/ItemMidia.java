public abstract class ItemMidia {
    private String titulo;
    private int anoLancamento;
    private double duracao;
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        if (duracao < 0) {
            System.out.println("A duração não pode ser negativa.");
            return;
        }else {
            this.duracao = duracao;
        } 
    }

    public ItemMidia(String titulo, int anoLancamento, double duracao) {
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.duracao = duracao;
    }

    void reproduzir() {
        System.out.println("Reproduzindo a mídia: " + titulo);
    }

}
