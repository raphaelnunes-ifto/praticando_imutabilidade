/**
 * Classe para você testar suas implementações.
 * Veja o README para mais detalhes.
 */
public class Principal {
    public static void main(final String[] args) { }// class

    // Imutável
    public record CidadeRecord(String nome) { }//class

    //Mutável
    public class Cidade {
        private String nome;

        public Cidade(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }
    }//class

    // Imutabilidade parcial
    public record PessoaRecordShallow(String nome, Cidade cidade) { }//class

    //Imutabilidade completa
    public record PessoaRecord(String nome, CidadeRecord cidade) { }//class

}
