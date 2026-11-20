import java.util.List;
import java.util.Scanner;

public class MenuImobiliaria {
    private final Imobiliaria imobiliaria;
    private final Scanner scanner = new Scanner(System.in);

    public MenuImobiliaria(Imobiliaria imobiliaria) {
        this.imobiliaria = imobiliaria;
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n=== IMOBILIARIA ===");
            System.out.println("1 - Cadastrar proprietario");
            System.out.println("2 - Listar imoveis por status");
            System.out.println("3 - Buscar imoveis por bairro");
            System.out.println("0 - Sair");
            opcao = lerInteiro("Escolha: ");

            switch (opcao) {
                case 1 -> cadastrarProprietario();
                case 2 -> listarPorStatus();
                case 3 -> buscarPorBairro();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarProprietario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Rua: ");
        String rua = scanner.nextLine();
        System.out.print("Numero: ");
        String numero = scanner.nextLine();
        System.out.print("Bairro: ");
        String bairro = scanner.nextLine();
        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        Endereco endereco = new Endereco(rua, numero, "", bairro, cidade, "PA", "");
        ClienteProprietario prop = new ClienteProprietario(nome, cpf, endereco, email, "", "", "");
        imobiliaria.cadastrarProprietario(prop);
        System.out.println("Proprietario cadastrado!");
    }

    private void listarPorStatus() {
        StatusImovel[] opcoes = StatusImovel.values();
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + " - " + opcoes[i]);
        }
        int escolha = lerInteiro("Status: ");
        if (escolha < 1 || escolha > opcoes.length) {
            System.out.println("Opcao invalida.");
            return;
        }
        mostrar(imobiliaria.filtrarPorStatus(opcoes[escolha - 1]));
    }

    private void buscarPorBairro() {
        System.out.print("Bairro: ");
        String bairro = scanner.nextLine();
        mostrar(imobiliaria.filtrarPorBairro(bairro));
    }

    private void
