import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Pet> listaPets = new ArrayList<>();
    private static final int LIMITE_PETS = 3;
    private static final String SENHA_ADMIN = "admin123";

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("=== Bem vindo ao PETCÃO ===");
            System.out.println("1 - Entrar como Administrador");
            System.out.println("2 - Entrar como Cliente");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    entrarAdmin();
                    break;
                case 2:
                    menuCliente();
                    break;
                case 3:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3);
    }

    //METODO PARA ENTRAR COMO ADMIN
    private static void entrarAdmin() {
        System.out.print("Digite a senha de administrador: ");
        String senha = sc.nextLine();

        if (senha.equals(SENHA_ADMIN)) {
            menuAdmin();
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    // MENU DO ADMINISTRADOR
    private static void menuAdmin() {
        int opcao;

        do {
            System.out.println("=== MENU ADMINISTRADOR ===");
            System.out.println("1 - Listar todos os pets");
            System.out.println("2 - Excluir um pet");
            System.out.println("3 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    listarPets();
                    break;
                case 2:
                    excluirPet();
                    break;
                case 3:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3);
    }

    // MENU DO CLIENTE
    private static void menuCliente() {
        int opcao;

        do {
            System.out.println("=== MENU CLIENTE ===");
            System.out.println("1 - Consultar preços dos serviços");
            System.out.println("2 - Incluir um pet");
            System.out.println("3 - Consultar pets cadastrados");
            System.out.println("4 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    consultarPrecos();
                    break;
                case 2:
                    incluirPet();
                    break;
                case 3:
                    consultarPets();
                    break;
                case 4:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);
    }

    // CONSULTAR PREÇOS DOS SERVIÇOS
    private static void consultarPrecos() {
        System.out.println("=== TABELA DE PREÇOS ===");
        System.out.println("Os preços variam conforme peso e idade do pet");

        System.out.print("Digite o peso do pet (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Digite a idade do pet (anos): ");
        int idade = sc.nextInt();
        sc.nextLine();

        System.out.print("Precisa de frete? (S/N): ");
        String frete = sc.nextLine();

        // Calcula os preços
        double precoBanho = calcularPrecoBanho(peso, idade);
        double precoTosa = calcularPrecoTosa(peso, idade);
        double valorFrete = frete.equalsIgnoreCase("S") ? 15.0 : 0.0;

        System.out.println("--- PREÇOS CALCULADOS ---");
        System.out.printf("Banho: R$ %.2f%n", precoBanho);
        System.out.printf("Tosa: R$ %.2f%n", precoTosa);
        System.out.printf("Banho e Tosa: R$ %.2f%n", precoBanho + precoTosa);
        System.out.printf("Tosa Higiênica: R$ %.2f%n", precoTosa);
        System.out.printf("Frete: R$ %.2f%n", valorFrete);
        System.out.printf("TOTAL (Banho + Tosa + Frete): R$ %.2f%n", (precoBanho + precoTosa + valorFrete));
    }

    // CALCULAR PREÇO DO BANHO
    private static double calcularPrecoBanho(double peso, int idade) {
        double precoBase;

        if (peso <= 10) {
            precoBase = 40.0;
        } else if (peso <= 20) {
            precoBase = 50.0;
        } else {
            precoBase = 60.0;
        }

        return precoBase;
    }

    // CALCULAR PREÇO DA TOSA
    private static double calcularPrecoTosa(double peso, int idade) {
        double precoBase;

        if (peso <= 10) {
            precoBase = 50.0;
        } else if (peso <= 20) {
            precoBase = 60.0;
        } else {
            precoBase = 70.0;
        }

        return precoBase;
    }

    private static void incluirPet() {

        if (listaPets.size() >= LIMITE_PETS) {
            System.out.println("ATENÇÃO: Limite de " + LIMITE_PETS + " pets atingido!");
            System.out.println("Não é possível cadastrar mais pets.");
            System.out.println("Entre em contato com o administrador para liberar vagas.");
            return;
        }

        System.out.println("=== CADASTRO DE PET ===");
        System.out.println("Vagas disponíveis: " + (LIMITE_PETS - listaPets.size()));

        System.out.print("Nome do pet: ");
        String nome = sc.nextLine();

        System.out.print("Raça: ");
        String raca = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();
        sc.nextLine();

        System.out.print("Nome do dono: ");
        String dono = sc.nextLine();


        Pet novoPet = new Pet(nome, raca, idade, peso, dono);
        listaPets.add(novoPet);

        System.out.println("Pet cadastrado com sucesso!");
        System.out.println("Vagas restantes: " + (LIMITE_PETS - listaPets.size()));
    }

    private static void consultarPets() {
        if (listaPets.isEmpty()) {
            System.out.println("Nenhum pet cadastrado ainda.");
        } else {
            System.out.println("=== PETS CADASTRADOS ===");
            for (int i = 0; i < listaPets.size(); i++) {
                Pet p = listaPets.get(i);
                System.out.println("--- Pet " + (i + 1) + " ---");
                System.out.println(p);
            }
            System.out.println("Total de pets: " + listaPets.size() + "/" + LIMITE_PETS);
        }
    }

    private static void listarPets() {
        consultarPets();
    }

    private static void excluirPet() {
        if (listaPets.isEmpty()) {
            System.out.println("Nenhum pet para excluir.");
            return;
        }

        listarPets();
        System.out.print("Digite o número do pet que deseja excluir: ");
        int indice = sc.nextInt();
        sc.nextLine();

        if (indice >= 1 && indice <= listaPets.size()) {
            Pet removido = listaPets.remove(indice - 1);
            System.out.println("Pet '" + removido.getNome() + "' removido com sucesso!");
            System.out.println("Vagas disponíveis agora: " + (LIMITE_PETS - listaPets.size()));
        } else {
            System.out.println("Número inválido!");
        }
    }

    }

class Pet {

    private String nome;
    private String raca;
    private int idade;
    private double peso;
    private String nomeDono;

    public Pet(String nome, String raca, int idade, double peso, String nomeDono) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
        this.peso = peso;
        this.nomeDono = nomeDono;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nRaça: " + raca +
                "\nIdade: " + idade + " anos" +
                "\nPeso: " + peso + " kg" +
                "\nDono: " + nomeDono;
    }
}