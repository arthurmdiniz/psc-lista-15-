public class TestePOOCompleto {
    public static void main(String[] args) {

        ItemMidia[] midias = new ItemMidia[6];
        midias[0] = new Filme("Interestelar", 2014, 169, "Christopher Nolan");
        midias[1] = new Musica("Bohemian Rhapsody", 1975, 5.55, "Queen");
        midias[2] = new Filme("Inception", 2010, 148, "Christopher Nolan");
        midias[3] = new Musica("Idol", 2023, 3.31, "Yoasoi");
        midias[4] = new Filme("Oppenheimer", 2023, 180, "Christopher Nolan");
        midias[5] = new Musica("One more light", 2017, 4.15, "Linkin Park");
        
        System.out.println("Teste 1: Polimorfismo com Classe Abstrata");
        for (ItemMidia midia : midias) {
            midia.reproduzir();
            System.out.print("\n"); //quebra de linha
        }

        System.out.println("\nTeste 2: Implementação de Interface");

        Avaliavel avaliavelFilme = (Avaliavel) midias[0];
        avaliavelFilme.receberAvaliacao(5);

        Avaliavel avaliavelMusica = (Avaliavel) midias[1];
        avaliavelMusica.receberAvaliacao(4);

        System.out.println("\nTeste 3: Encapsulamento");

        Filme filmeTeste = (Filme) midias[2];
        System.out.println("Alterando duração para -999.");
        filmeTeste.setDuracao(-999); 

    }

 



}
