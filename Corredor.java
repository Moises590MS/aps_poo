package APS;
import java.util.Scanner;
public class Corredor {

    // Encapsulamento: atributos privados
    private String nome;
    private int idade;
    private String categoria;

    // Construtor vazio
    public Corredor() {}

    // Construtor com parâmetros
    public Corredor (String nome, int idade, String categoria) {
        this.nome = nome;
        this.idade = idade;
        this.categoria = categoria;
    }

    // Métodos de Entrada de dados
    public void CadastrarCorredor() {
        Scanner sc = new Scanner(System.in);

        System.out.print("nome: ");
        this.nome = sc.nextLine();

        System.out.print("idade:");
        this.idade = sc.nextInt();
        sc.nextLine(); // limpa o buffer

        System.out.print("Categoria: ");
        this.categoria = sc.nextLine();
    }

    // Métodos de Saida de Dados

    public void ExibirDetalhes() {
        System.out.println("\n- Corredor -");
        System.out.println("nome: "+ nome);
        System.out.println("idade: "+ idade);
        System.out.println("Categoria: "+ categoria);
    }

    // Getters e Setters (Encapsulamento)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

}
