public class Filme extends ItemMidia implements Avaliavel {
    private String diretor;

    public Filme(String titulo, int anoLancamento, double duracao, String diretor) {
        super(titulo, anoLancamento, duracao);
        this.diretor = diretor;
    }

    @Override
    void reproduzir() {
        System.out.print("Iniciando a reprodução do filme: [" + getTitulo() + "], dirigido por [" + diretor + "]. Duração: [" + getDuracao() + "] minutos.    ");
    }

    @Override
    public void receberAvaliacao(int nota) {
        System.out.println("O filme [" + getTitulo() + "] recebeu a nota: " + nota + ".");
    }


    
}
