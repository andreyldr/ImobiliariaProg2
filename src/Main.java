import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Imobiliaria imobiliaria = new Imobiliaria();
    static List<Transacao> transacoes = new ArrayList<>();

    public static void main(String[] args) {
        carregarDados();

        Funcionario logado = null;
        int tentativas = 0;
        while (logado == null && tentativas < 3) {
            System.out.print("Usuario: ");
            String usuario = sc.nextLine();
            System.out.print("Senha: ");
            String senha = criptografar(sc.nextLine());
            for (Funcionario f : imobiliaria.getFuncionarios()) {
                if (f.autenticar(usuario, senha)) {
                    logado = f;
                }
            }
            if (logado == null) {
                System.out.println("Usuario ou senha incorretos");
                tentativas++;
            }
        }
        if (logado == null) {
            System.out.println("Acesso negado");
            return;
        }

        int opcao;
        do {
            System.out.println();
            System.out.println("1 - Cadastrar proprietario");
            System.out.println("2 - Cadastrar cliente usuario");
            System.out.println("3 - Cadastrar funcionario");
            System.out.println("4 - Cadastrar imovel");
            System.out.println("5 - Listar imoveis");
            System.out.println("6 - Buscar imoveis por status");
            System.out.println("7 - Buscar imoveis por bairro");
            System.out.println("8 - Buscar por quantidade de quartos");
            System.out.println("9 - Atualizar imovel");
            System.out.println("10 - Excluir imovel");
            System.out.println("11 - Vender imovel");
            System.out.println("12 - Alugar imovel");
            System.out.println("13 - Listar transacoes");
            System.out.println("14 - Ver funcionarios");
            System.out.println("15 - Listar clientes");
            System.out.println("16 - Imoveis de um proprietario");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = lerInt();

            if (opcao == 1) {
                cadastrarProprietario();
            } else if (opcao == 2) {
                cadastrarUsuario();
            } else if (opcao == 3) {
                cadastrarFuncionario();
            } else if (opcao == 4) {
                Imovel novo = criarImovel();
                if (novo != null) {
                    imobiliaria.cadastrarImovel(novo);
                    System.out.println("Imovel cadastrado");
                }
            } else if (opcao == 5) {
                mostrarImoveis(imobiliaria.listarImoveis());
            } else if (opcao == 6) {
                buscarStatus();
            } else if (opcao == 7) {
                System.out.print("Bairro: ");
                String bairro = sc.nextLine();
                mostrarImoveis(imobiliaria.buscarPorBairro(bairro));
            } else if (opcao == 8) {
                buscarQuartos();
            } else if (opcao == 9) {
                atualizarImovel();
            } else if (opcao == 10) {
                excluirImovel();
            } else if (opcao == 11) {
                vender(logado);
            } else if (opcao == 12) {
                alugar(logado);
            } else if (opcao == 13) {
                listarTransacoes();
            } else if (opcao == 14) {
                verFuncionarios();
            } else if (opcao == 15) {
                listarClientes();
            } else if (opcao == 16) {
                imoveisDoProprietario();
            } else if (opcao != 0) {
                System.out.println("Opcao invalida");
            }
        } while (opcao != 0);

        sc.close();
    }

    static void cadastrarProprietario() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        Endereco end = lerEndereco();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Sexo: ");
        String sexo = sc.nextLine();
        System.out.print("Estado civil: ");
        String estadoCivil = sc.nextLine();
        System.out.print("Profissao: ");
        String profissao = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        ClienteProprietario p = new ClienteProprietario(nome, cpf, end, email, sexo, estadoCivil, profissao);
        p.adicionarTelefone(telefone);
        imobiliaria.cadastrarProprietario(p);
        System.out.println("Proprietario cadastrado");
    }

    static void cadastrarUsuario() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        Endereco end = lerEndereco();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Sexo: ");
        String sexo = sc.nextLine();
        System.out.print("Estado civil: ");
        String estadoCivil = sc.nextLine();
        System.out.print("Profissao: ");
        String profissao = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        ClienteUsuario u = new ClienteUsuario(nome, cpf, end, email, sexo, estadoCivil, profissao);
        u.adicionarTelefone(telefone);

        System.out.print("Quantos fiadores? ");
        int qtdFiadores = lerInt();
        for (int i = 0; i < qtdFiadores; i++) {
            System.out.print("Nome do fiador: ");
            u.adicionarFiador(sc.nextLine());
        }
        System.out.print("Quantas indicacoes? ");
        int qtdIndicacoes = lerInt();
        for (int i = 0; i < qtdIndicacoes; i++) {
            System.out.print("Nome de quem indicou: ");
            u.adicionarIndicacao(sc.nextLine());
        }

        imobiliaria.cadastrarUsuario(u);
        System.out.println("Cliente cadastrado");
    }

    static void cadastrarFuncionario() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        Endereco end = lerEndereco();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("Celular: ");
        String celular = sc.nextLine();
        System.out.print("Data de ingresso (aaaa-mm-dd): ");
        LocalDate ingresso = lerData();
        System.out.print("Cargo: ");
        String cargo = sc.nextLine();
        System.out.print("Salario base: ");
        double salario = lerDouble();
        System.out.print("Percentual de comissao: ");
        double percentual = lerDouble();
        System.out.print("Usuario: ");
        String usuario = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

        CredenciaisAcesso cred = new CredenciaisAcesso(usuario, criptografar(senha));
        Funcionario f = new Funcionario(nome, cpf, end, telefone, celular, ingresso, cargo, salario, percentual, cred);
        f.adicionarTelefone(telefone);
        f.adicionarTelefone(celular);
        imobiliaria.cadastrarFuncionario(f);
        System.out.println("Funcionario cadastrado");
    }

    static Imovel criarImovel() {
        List<ClienteProprietario> proprietarios = imobiliaria.getProprietarios();
        if (proprietarios.isEmpty()) {
            System.out.println("Cadastre um proprietario primeiro");
            return null;
        }
        System.out.println("1 - Casa");
        System.out.println("2 - Apartamento");
        System.out.println("3 - Sala comercial");
        System.out.println("4 - Terreno");
        System.out.print("Tipo: ");
        int tipo = lerInt();
        if (tipo < 1 || tipo > 4) {
            System.out.println("Tipo invalido");
            return null;
        }

        System.out.println("1 - Venda");
        System.out.println("2 - Locacao");
        System.out.print("Finalidade: ");
        int finalidade = lerInt();
        StatusImovel status = StatusImovel.DISPONIVEL_VENDA;
        if (finalidade == 2) {
            status = StatusImovel.DISPONIVEL_LOCACAO;
        }

        LocalDate dataConstrucao = null;
        if (tipo != 4) {
            System.out.print("Data de construcao (aaaa-mm-dd): ");
            dataConstrucao = lerData();
        }
        Endereco end = lerEndereco();
        System.out.print("Valor sugerido: ");
        double valor = lerDouble();
        System.out.print("Data de disponibilizacao (aaaa-mm-dd): ");
        LocalDate dataDisp = lerData();

        Imovel imovel;
        if (tipo == 1 || tipo == 2) {
            System.out.print("Quartos: ");
            int quartos = lerInt();
            System.out.print("Suites: ");
            int suites = lerInt();
            System.out.print("Salas de estar: ");
            int estar = lerInt();
            System.out.print("Salas de jantar: ");
            int jantar = lerInt();
            System.out.print("Vagas de garagem: ");
            int vagas = lerInt();
            System.out.print("Area em m2: ");
            double area = lerDouble();
            System.out.print("Armario embutido (s/n): ");
            boolean armario = sc.nextLine().equalsIgnoreCase("s");
            System.out.print("Descricao: ");
            String descricao = sc.nextLine();

            if (tipo == 1) {
                imovel = new Casa(dataConstrucao, status, end, valor, dataDisp, quartos, suites, estar, jantar, vagas, area, armario, descricao);
            } else {
                System.out.print("Andar: ");
                int andar = lerInt();
                System.out.print("Valor do condominio: ");
                double condominio = lerDouble();
                System.out.print("Portaria 24h (s/n): ");
                boolean portaria = sc.nextLine().equalsIgnoreCase("s");
                imovel = new Apartamento(dataConstrucao, status, end, valor, dataDisp, quartos, suites, estar, jantar, vagas, area, armario, descricao, andar, condominio, portaria);
            }
        } else if (tipo == 3) {
            System.out.print("Area em m2: ");
            double area = lerDouble();
            System.out.print("Banheiros: ");
            int banheiros = lerInt();
            System.out.print("Comodos: ");
            int comodos = lerInt();
            imovel = new SalaComercial(dataConstrucao, status, end, valor, dataDisp, area, banheiros, comodos);
        } else {
            System.out.print("Area em m2: ");
            double area = lerDouble();
            System.out.print("Largura: ");
            double largura = lerDouble();
            System.out.print("Comprimento: ");
            double comprimento = lerDouble();
            System.out.print("Aclive ou declive: ");
            String aclive = sc.nextLine();
            imovel = new Terreno(dataConstrucao, status, end, valor, dataDisp, area, largura, comprimento, aclive);
        }

        for (int i = 0; i < proprietarios.size(); i++) {
            System.out.println((i + 1) + " - " + proprietarios.get(i).getNome());
        }
        System.out.print("Proprietario: ");
        int p = lerInt() - 1;
        if (p < 0 || p >= proprietarios.size()) {
            System.out.println("Proprietario invalido, imovel nao cadastrado");
            return null;
        }
        imovel.adicionarProprietario(proprietarios.get(p));
        return imovel;
    }

    static void mostrarImoveis(List<Imovel> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum imovel encontrado");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            Imovel im = lista.get(i);
            System.out.println((i + 1) + " - " + im.getCategoria() + " | " + im.getStatus() + " | " + im.getEndereco().getEnderecoCompleto() + " | Valor: " + im.getValorSugerido());
            if (im instanceof Casa) {
                Casa c = (Casa) im;
                System.out.println("   Quartos: " + c.getQuantidadeQuartos() + ", suites: " + c.getQuantidadeSuites() + ", salas de estar: " + c.getQuantidadeSalasEstar() + ", salas de jantar: " + c.getQuantidadeSalasJantar() + ", vagas: " + c.getVagasGaragem() + ", area: " + c.getAreaMetrosQuadrados() + ", armario embutido: " + c.isPossuiArmarioEmbutido() + ", " + c.getDescricao());
            } else if (im instanceof Apartamento) {
                Apartamento a = (Apartamento) im;
                System.out.println("   Quartos: " + a.getQuantidadeQuartos() + ", suites: " + a.getQuantidadeSuites() + ", salas de estar: " + a.getQuantidadeSalasEstar() + ", salas de jantar: " + a.getQuantidadeSalasJantar() + ", vagas: " + a.getVagasGaragem() + ", area: " + a.getAreaMetrosQuadrados() + ", armario embutido: " + a.isPossuiArmarioEmbutido() + ", " + a.getDescricao());
                System.out.println("   Andar: " + a.getAndar() + ", condominio: " + a.getValorCondominio() + ", portaria 24h: " + a.isPortaria24h());
            } else if (im instanceof SalaComercial) {
                SalaComercial s = (SalaComercial) im;
                System.out.println("   Area: " + s.getAreaMetrosQuadrados() + ", banheiros: " + s.getQuantidadeBanheiros() + ", comodos: " + s.getQuantidadeComodos());
            } else if (im instanceof Terreno) {
                Terreno t = (Terreno) im;
                System.out.println("   Area: " + t.getAreaMetrosQuadrados() + ", largura: " + t.getLargura() + ", comprimento: " + t.getComprimento() + ", " + t.getAcliveDeclive());
            }
            System.out.println("   Construcao: " + im.getDataConstrucao() + ", disponivel desde: " + im.getDataDisponibilizacao());
            for (ClienteProprietario p : im.getProprietarios()) {
                System.out.println("   Proprietario: " + p.getNome());
            }
            if (im.getClienteUsuario() != null) {
                System.out.println("   Cliente: " + im.getClienteUsuario().getNome() + ", valor fechado: " + im.getValorRealFechado() + ", valor da imobiliaria: " + im.getValorDestinadoImobiliaria() + ", conclusao: " + im.getDataConclusao());
            }
        }
    }

    static void buscarStatus() {
        StatusImovel[] lista = StatusImovel.values();
        for (int i = 0; i < lista.length; i++) {
            System.out.println((i + 1) + " - " + lista[i]);
        }
        System.out.print("Status: ");
        int op = lerInt() - 1;
        if (op < 0 || op >= lista.length) {
            System.out.println("Opcao invalida");
            return;
        }
        mostrarImoveis(imobiliaria.buscarPorStatus(lista[op]));
    }

    static void buscarQuartos() {
        System.out.print("Quantidade de quartos desejada: ");
        int quartos = lerInt();

        List<Casa> casas = new ArrayList<>();
        List<Apartamento> apartamentos = new ArrayList<>();
        for (Imovel imovel : imobiliaria.listarImoveis()) {
            if (imovel instanceof Casa) {
                Casa c = (Casa) imovel;
                if (c.getQuantidadeQuartos() == quartos) {
                    casas.add(c);
                }
            } else if (imovel instanceof Apartamento) {
                Apartamento a = (Apartamento) imovel;
                if (a.getQuantidadeQuartos() == quartos) {
                    apartamentos.add(a);
                }
            }
        }

        System.out.println("Casas com " + quartos + " quartos: " + casas.size());
        for (int i = 0; i < casas.size(); i++) {
            Casa c = casas.get(i);
            System.out.println("Casa numero " + (i + 1) + " | Valor: " + c.getValorSugerido() + " | Bairro: " + c.getEndereco().getBairro() + " | Status: " + c.getStatus());
        }
        System.out.println("Apartamentos com " + quartos + " quartos: " + apartamentos.size());
        for (int i = 0; i < apartamentos.size(); i++) {
            Apartamento a = apartamentos.get(i);
            System.out.println("Apartamento numero " + (i + 1) + " | Valor: " + a.getValorSugerido() + " | Bairro: " + a.getEndereco().getBairro() + " | Status: " + a.getStatus());
        }
        if (casas.isEmpty() && apartamentos.isEmpty()) {
            System.out.println("Nenhum imovel encontrado");
            return;
        }

        System.out.print("Escolha o tipo (1 para Casa, 2 para Apartamento, 0 para voltar): ");
        int tipo = lerInt();
        if (tipo == 1 && !casas.isEmpty()) {
            System.out.print("Digite o numero da casa (o numero que aparece na lista acima): ");
            int i = lerInt() - 1;
            if (i >= 0 && i < casas.size()) {
                System.out.println("Voce escolheu a casa do bairro " + casas.get(i).getEndereco().getBairro() + " no valor de " + casas.get(i).getValorSugerido());
            } else {
                System.out.println("Opcao invalida");
            }
        } else if (tipo == 2 && !apartamentos.isEmpty()) {
            System.out.print("Digite o numero do apartamento (o numero que aparece na lista acima): ");
            int i = lerInt() - 1;
            if (i >= 0 && i < apartamentos.size()) {
                System.out.println("Voce escolheu o apartamento do bairro " + apartamentos.get(i).getEndereco().getBairro() + " no valor de " + apartamentos.get(i).getValorSugerido());
            } else {
                System.out.println("Opcao invalida");
            }
        } else if (tipo != 0) {
            System.out.println("Nao ha imoveis para essa escolha");
        }
    }

    static void atualizarImovel() {
        List<Imovel> lista = imobiliaria.listarImoveis();
        if (lista.isEmpty()) {
            System.out.println("Nenhum imovel cadastrado");
            return;
        }
        mostrarImoveis(lista);
        System.out.print("Numero do imovel que sera substituido: ");
        int i = lerInt() - 1;
        if (i < 0 || i >= lista.size()) {
            System.out.println("Opcao invalida");
            return;
        }
        System.out.println("Digite os dados do novo imovel");
        Imovel novo = criarImovel();
        if (novo != null) {
            imobiliaria.atualizarImovel(lista.get(i), novo);
            System.out.println("Imovel atualizado");
        }
    }

    static void excluirImovel() {
        List<Imovel> lista = imobiliaria.listarImoveis();
        if (lista.isEmpty()) {
            System.out.println("Nenhum imovel cadastrado");
            return;
        }
        mostrarImoveis(lista);
        System.out.print("Numero do imovel que sera excluido: ");
        int i = lerInt() - 1;
        if (i < 0 || i >= lista.size()) {
            System.out.println("Opcao invalida");
            return;
        }
        imobiliaria.excluirImovel(lista.get(i));
        System.out.println("Imovel excluido");
    }

    static void vender(Funcionario funcionario) {
        List<Imovel> disponiveis = imobiliaria.buscarPorStatus(StatusImovel.DISPONIVEL_VENDA);
        List<ClienteUsuario> usuarios = imobiliaria.getUsuarios();
        if (disponiveis.isEmpty() || usuarios.isEmpty()) {
            System.out.println("Nao ha imovel para venda ou cliente cadastrado");
            return;
        }
        for (int i = 0; i < disponiveis.size(); i++) {
            Imovel im = disponiveis.get(i);
            System.out.println((i + 1) + " - " + im.getCategoria() + " | " + im.getEndereco().getEnderecoCompleto() + " | " + im.getValorSugerido());
        }
        System.out.print("Imovel: ");
        int i = lerInt() - 1;
        for (int j = 0; j < usuarios.size(); j++) {
            System.out.println((j + 1) + " - " + usuarios.get(j).getNome());
        }
        System.out.print("Comprador: ");
        int c = lerInt() - 1;
        if (i < 0 || i >= disponiveis.size() || c < 0 || c >= usuarios.size()) {
            System.out.println("Opcao invalida");
            return;
        }
        System.out.print("Data (aaaa-mm-dd): ");
        LocalDate data = lerData();
        System.out.print("Forma de pagamento: ");
        String pagamento = sc.nextLine();
        System.out.print("Valor real: ");
        double valor = lerDouble();
        System.out.print("Valor da imobiliaria: ");
        double valorImob = lerDouble();

        if (valor <= 0 || valorImob < 0 || valorImob > valor) {
            System.out.println("Valores invalidos. O valor da imobiliaria nao pode ser maior que o valor real");
            return;
        }

        Imovel imovel = disponiveis.get(i);
        ClienteUsuario cliente = usuarios.get(c);
        imovel.concluirNegociacao(StatusImovel.VENDIDO, cliente, valor, valorImob);
        Transacao t = new Transacao(data, pagamento, valor, valorImob, imovel, cliente, funcionario);
        funcionario.registrarComissao(t.getValorComissaoFuncionario());
        transacoes.add(t);
        System.out.println("Venda realizada");
        mostrarTransacao(t);
    }

    static void alugar(Funcionario funcionario) {
        List<Imovel> disponiveis = imobiliaria.buscarPorStatus(StatusImovel.DISPONIVEL_LOCACAO);
        List<ClienteUsuario> usuarios = imobiliaria.getUsuarios();
        if (disponiveis.isEmpty() || usuarios.isEmpty()) {
            System.out.println("Nao ha imovel para locacao ou cliente cadastrado");
            return;
        }
        for (int i = 0; i < disponiveis.size(); i++) {
            Imovel im = disponiveis.get(i);
            System.out.println((i + 1) + " - " + im.getCategoria() + " | " + im.getEndereco().getEnderecoCompleto() + " | " + im.getValorSugerido());
        }
        System.out.print("Imovel: ");
        int i = lerInt() - 1;
        for (int j = 0; j < usuarios.size(); j++) {
            System.out.println((j + 1) + " - " + usuarios.get(j).getNome());
        }
        System.out.print("Locatario: ");
        int c = lerInt() - 1;
        if (i < 0 || i >= disponiveis.size() || c < 0 || c >= usuarios.size()) {
            System.out.println("Opcao invalida");
            return;
        }
        System.out.print("Data (aaaa-mm-dd): ");
        LocalDate data = lerData();
        System.out.print("Forma de pagamento: ");
        String pagamento = sc.nextLine();
        System.out.print("Valor real: ");
        double valor = lerDouble();
        System.out.print("Valor da imobiliaria: ");
        double valorImob = lerDouble();

        if (valor <= 0 || valorImob < 0 || valorImob > valor) {
            System.out.println("Valores invalidos. O valor da imobiliaria nao pode ser maior que o valor real");
            return;
        }

        Imovel imovel = disponiveis.get(i);
        ClienteUsuario cliente = usuarios.get(c);
        try {
            cliente.validarRequisitosLocacao();
            imovel.concluirNegociacao(StatusImovel.LOCADO, cliente, valor, valorImob);
            Transacao t = new Transacao(data, pagamento, valor, valorImob, imovel, cliente, funcionario);
            funcionario.registrarComissao(t.getValorComissaoFuncionario());
            transacoes.add(t);
            System.out.println("Locacao realizada");
            mostrarTransacao(t);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static void mostrarTransacao(Transacao t) {
        System.out.println("Contrato: " + t.getNumeroContrato());
        System.out.println("Data: " + t.getDataTransacao());
        System.out.println("Imovel: " + t.getImovel().getEndereco().getEnderecoCompleto());
        System.out.println("Cliente: " + t.getCliente().getNome());
        System.out.println("Funcionario: " + t.getFuncionario().getNome());
        System.out.println("Pagamento: " + t.getFormaPagamento());
        System.out.println("Valor: " + t.getValorReal());
        System.out.println("Valor da imobiliaria: " + t.getValorDestinadoImobiliaria());
        System.out.println("Comissao do funcionario: " + t.getValorComissaoFuncionario());
    }

    static void listarTransacoes() {
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transacao realizada");
        }
        for (Transacao t : transacoes) {
            mostrarTransacao(t);
            System.out.println();
        }
    }

    static void verFuncionarios() {
        for (Funcionario f : imobiliaria.getFuncionarios()) {
            System.out.println(f.getNome() + " | CPF: " + f.getCpf() + " | Cargo: " + f.getCargo());
            System.out.println("Telefone: " + f.getTelefone() + " | Celular: " + f.getTelefoneCelular() + " | Ingresso: " + f.getDataIngresso());
            System.out.println("Salario base: " + f.getSalarioBase() + " | Percentual de comissao: " + f.getPercentualComissao());
            System.out.println("Comissoes acumuladas: " + f.getTotalComissoesAcumuladas() + " | Salario total: " + f.calcularSalarioTotal());
            System.out.println();
        }
    }

    static void listarClientes() {
        System.out.println("Proprietarios:");
        for (ClienteProprietario p : imobiliaria.getProprietarios()) {
            System.out.println(p.getNome() + " | " + p.getCpf() + " | " + p.getEmail() + " | " + p.getSexo() + " | " + p.getEstadoCivil() + " | " + p.getProfissao() + " | " + p.getTelefonesContato() + " | " + p.getEndereco().getEnderecoCompleto());
        }
        System.out.println("Usuarios:");
        for (ClienteUsuario u : imobiliaria.getUsuarios()) {
            System.out.println(u.getNome() + " | " + u.getCpf() + " | " + u.getEmail() + " | " + u.getSexo() + " | " + u.getEstadoCivil() + " | " + u.getProfissao() + " | " + u.getTelefonesContato() + " | " + u.getEndereco().getEnderecoCompleto());
            System.out.println("Fiadores: " + u.getFiadores() + " | Indicacoes: " + u.getIndicacoes());
        }
    }

    static void imoveisDoProprietario() {
        List<ClienteProprietario> proprietarios = imobiliaria.getProprietarios();
        for (int i = 0; i < proprietarios.size(); i++) {
            System.out.println((i + 1) + " - " + proprietarios.get(i).getNome());
        }
        System.out.print("Proprietario: ");
        int p = lerInt() - 1;
        if (p < 0 || p >= proprietarios.size()) {
            System.out.println("Opcao invalida");
            return;
        }
        mostrarImoveis(proprietarios.get(p).getImoveisPropriedade());
    }

    static Endereco lerEndereco() {
        System.out.print("Logradouro: ");
        String logradouro = sc.nextLine();
        System.out.print("Numero: ");
        String numero = sc.nextLine();
        System.out.print("Complemento: ");
        String complemento = sc.nextLine();
        System.out.print("Bairro: ");
        String bairro = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("Estado: ");
        String estado = sc.nextLine();
        System.out.print("CEP: ");
        String cep = sc.nextLine();
        return new Endereco(logradouro, numero, complemento, bairro, cidade, estado, cep);
    }

    static int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Valor invalido, digite um numero inteiro: ");
            }
        }
    }

    static double lerDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.print("Valor invalido, digite um numero: ");
            }
        }
    }

    static LocalDate lerData() {
        while (true) {
            try {
                return LocalDate.parse(sc.nextLine());
            } catch (DateTimeParseException e) {
                System.out.print("Data invalida, use aaaa-mm-dd: ");
            }
        }
    }

    // a senha precisa ter pelo menos 128 caracteres, entao completo com "a"
    static String criptografar(String senha) {
        String resultado = senha;
        while (resultado.length() < 128) {
            resultado = resultado + "a";
        }
        return resultado;
    }

    static void carregarDados() {
        Endereco endProp = new Endereco("Rua das Flores", "100", "", "Centro", "Maraba", "PA", "68500-000");
        ClienteProprietario prop1 = new ClienteProprietario("Carlos Silva", "111.111.111-11", endProp, "carlos@email.com", "Masculino", "Casado", "Empresario");
        prop1.adicionarTelefone("94991112222");
        imobiliaria.cadastrarProprietario(prop1);

        Endereco endFunc = new Endereco("Av. Tocantins", "200", "Sala 2", "Cidade Nova", "Maraba", "PA", "68501-000");
        CredenciaisAcesso cred = new CredenciaisAcesso("andrey", criptografar("123"));
        Funcionario func1 = new Funcionario("Ana Souza", "222.222.222-22", endFunc, "9433221100", "94998887766", LocalDate.of(2024, 3, 10), "Corretora", 2500.0, 5.0, cred);
        func1.adicionarTelefone("9433221100");
        imobiliaria.cadastrarFuncionario(func1);

        Endereco endCasa1 = new Endereco("Rua Principal", "50", "", "Nova Maraba", "Maraba", "PA", "68506-000");
        Casa casa1 = new Casa(LocalDate.of(2020, 5, 15), StatusImovel.DISPONIVEL_VENDA, endCasa1, 450000.0, LocalDate.of(2026, 10, 1), 3, 1, 2, 1, 2, 180.0, true, "Casa terrea ampla");
        casa1.adicionarProprietario(prop1);
        imobiliaria.cadastrarImovel(casa1);

        Endereco endCasa2 = new Endereco("Rua das Palmeiras", "85", "", "Cidade Nova", "Maraba", "PA", "68502-000");
        Casa casa2 = new Casa(LocalDate.of(2019, 8, 20), StatusImovel.DISPONIVEL_LOCACAO, endCasa2, 2200.0, LocalDate.of(2026, 10, 5), 2, 1, 1, 1, 1, 120.0, false, "Casa com quintal");
        casa2.adicionarProprietario(prop1);
        imobiliaria.cadastrarImovel(casa2);

        Endereco endApto = new Endereco("Av. VP-8", "300", "Apto 402", "Nova Maraba", "Maraba", "PA", "68507-000");
        Apartamento apto1 = new Apartamento(LocalDate.of(2022, 2, 10), StatusImovel.DISPONIVEL_VENDA, endApto, 320000.0, LocalDate.of(2026, 10, 10), 2, 1, 1, 1, 1, 75.0, true, "Apartamento vista livre", 4, 550.0, true);
        apto1.adicionarProprietario(prop1);
        imobiliaria.cadastrarImovel(apto1);

        Endereco endSala = new Endereco("Av. Antonio Maia", "1200", "Sala 5", "Cidade Nova", "Maraba", "PA", "68502-100");
        SalaComercial sala = new SalaComercial(LocalDate.of(2021, 6, 1), StatusImovel.DISPONIVEL_LOCACAO, endSala, 3500.0, LocalDate.of(2026, 10, 20), 45.0, 1, 2);
        sala.adicionarProprietario(prop1);
        imobiliaria.cadastrarImovel(sala);

        Endereco endTerreno = new Endereco("Rua Nova", "S/N", "", "Nova Maraba", "Maraba", "PA", "68506-100");
        Terreno terreno = new Terreno(null, StatusImovel.DISPONIVEL_VENDA, endTerreno, 150000.0, LocalDate.of(2026, 10, 25), 300.0, 10.0, 30.0, "Plano");
        terreno.adicionarProprietario(prop1);
        imobiliaria.cadastrarImovel(terreno);

        Endereco endUser1 = new Endereco("Folha 28", "15", "", "Nova Maraba", "Maraba", "PA", "68507-000");
        ClienteUsuario user1 = new ClienteUsuario("Marcos Lima", "333.333.333-33", endUser1, "marcos@email.com", "Masculino", "Solteiro", "Engenheiro");
        user1.adicionarTelefone("94997776655");
        user1.adicionarFiador("Roberto Lima");
        user1.adicionarIndicacao("Paulo Mendes");
        user1.adicionarIndicacao("Lucas Rocha");
        imobiliaria.cadastrarUsuario(user1);

        Endereco endUser2 = new Endereco("Folha 31", "22", "", "Nova Maraba", "Maraba", "PA", "68507-100");
        ClienteUsuario user2 = new ClienteUsuario("Julia Alves", "444.444.444-44", endUser2, "julia@email.com", "Feminino", "Solteira", "Professora");
        user2.adicionarTelefone("94996665544");
        imobiliaria.cadastrarUsuario(user2);
    }
}