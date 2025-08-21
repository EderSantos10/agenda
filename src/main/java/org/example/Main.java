import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe que representa um contato
class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Telefone: " + telefone + " | Email: " + email;
    }
}

// Classe que gerencia a lista de contatos
class GerenciadorContatos {
    private List<Contato> contatos = new ArrayList<>();

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
        System.out.println("✅ Contato adicionado com sucesso!");
    }

    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("📂 Nenhum contato cadastrado.");
        } else {
            System.out.println("\n📒 Lista de Contatos:");
            for (Contato c : contatos) {
                System.out.println(c);
            }
        }
    }

    public void removerContato(String nome) {
        Contato encontrado = null;
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                encontrado = c;
                break;
            }
        }

        if (encontrado != null) {
            contatos.remove(encontrado);
            System.out.println("🗑️ Contato removido com sucesso!");
        } else {
            System.out.println("⚠️ Contato não encontrado.");
        }
    }
}

// Classe principal com menu
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorContatos gerenciador = new GerenciadorContatos();

        int opcao;
        do {
            System.out.println("\n===== MENU CONTATOS =====");
            System.out.println("1️⃣  Adicionar contato");
            System.out.println("2️⃣  Listar contatos");
            System.out.println("3️⃣  Remover contato");
            System.out.println("0️⃣  Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Digite o email: ");
                    String email = scanner.nextLine();

                    gerenciador.adicionarContato(new Contato(nome, telefone, email));
                }
                case 2 -> gerenciador.listarContatos();
                case 3 -> {
                    System.out.print("Digite o nome do contato para remover: ");
                    String nomeRemover = scanner.nextLine();
                    gerenciador.removerContato(nomeRemover);
                }
                case 0 -> System.out.println("👋 Saindo do sistema...");
                default -> System.out.println("⚠️ Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
