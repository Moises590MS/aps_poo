package APS;

import java.util.Scanner;

public class EventoEsportivo {

    // Encapsulamento: atributos privados
    private String nome;
    private String data;
    private String local;
    private Double distancia;

    //construtor vazio
    public EventoEsportivo() {}

    //Construtor com parâmetros
    public EventoEsportivo (String nome, String data, String local, Double distancia) {
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.distancia = distancia;
    }

    //Métodos de entrada de dados
    public void CadatrarEventos () {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do Evento: ");
            this.nome = sc.nextLine();

        System.out.print("Data: ");
        this.data = sc.nextLine();

        System.out.print("Local: ");
        this.local = sc.nextLine();

        System.out.print("Distância: ");
        this.distancia = sc.nextDouble();
        }

        // Métodos Saída de Dados
    public void ExibirDetalhes () {
        System.out.println("\n- Evento -");
        System.out.println("nome: "+ nome);
        System.out.println("data: "+ data);
        System.out.println("local: "+ local);
        System.out.println("Distância: "+ distancia + "km");
    }

    // Getters e Setters (Encapsulamento)

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public double getDistancia() { return distancia; }
    public void setDistancia(double distancia) { this.distancia = distancia;}

}

