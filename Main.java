import java.util.*;

public class Main {

    //lista:

    static ArrayList<Pessoa> lista = new ArrayList<>();

    //main

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int escolha;

        //Menu:

        do {
            System.out.println("\n========== MENU =========");

            System.out.println("1 - Adicionar");
            System.out.println("2 - Excluir");
            System.out.println("3 - Alterar");
            System.out.println("4 - Imprimir");
            System.out.println("5 - Imprimir todos");
            System.out.println("6 - Ordenar");
            System.out.println("7 - Sair");

            System.out.print("Digite o número da opção: ");
            escolha = scanner.nextInt();
            scanner.nextLine(); // importante!

            switch (escolha) {

                case 1:
                    adicionar(scanner);
                    break;

                case 2:
                    excluir(scanner);
                    break;

                case 3:
                    alterar(scanner);
                    break;

                case 4:
                    imprimir(scanner);
                    break;

                case 5:
                    imprimirTodos();
                    break;

                case 6:
                    ordenar();
                    break;

                case 7:
                    System.out.println("Saindo... tchau!");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }

        } while (escolha != 7);

        scanner.close();
    }

    //métodos:

    //adicionar

    static void adicionar(Scanner sc) {
    System.out.print("CPF: ");
    String cpf = sc.nextLine();

    if (buscar(cpf) != null) {
        System.out.println("CPF já cadastrado!");
        return;
    }

    System.out.print("Nome: ");
    String nome = sc.nextLine();

    System.out.print("Endereço: ");
    String endereco = sc.nextLine();

    System.out.print("Telefone: ");
    String telefone = sc.nextLine();

    System.out.print("Email: ");
    String email = sc.nextLine();

    lista.add(new Pessoa(nome, endereco, cpf, telefone, email));
}

//buscar

static Pessoa buscar(String cpf) {
    for (Pessoa p : lista) {
        if (p.getCpf().equals(cpf)) {
            return p; //encontrou
        }
    }
    return null; //não encontrou
}

//excluir

static void excluir(Scanner sc) {
    System.out.print("CPF: ");
    String cpf = sc.nextLine();

    Pessoa p = buscar(cpf);

    if (p != null) {
        lista.remove(p);
    }
}

//alterar

static void alterar(Scanner sc) {
    System.out.print("CPF: ");
    String cpf = sc.nextLine();

    Pessoa p = buscar(cpf);

    if (p == null) {
        System.out.println("CPF não cadastrado!");
        return;
    }

    System.out.print("Novo nome (ENTER para manter): ");
    String nome = sc.nextLine();
    if (!nome.isEmpty()) p.setNome(nome);

    System.out.print("Novo endereço (ENTER para manter): ");
    String endereco = sc.nextLine();
    if (!endereco.isEmpty()) p.setEndereco(endereco);

    System.out.print("Novo telefone (ENTER para manter): ");
    String telefone = sc.nextLine();
    if (!telefone.isEmpty()) p.setTelefone(telefone);

    System.out.print("Novo email (ENTER para manter): ");
    String email = sc.nextLine();
    if (!email.isEmpty()) p.setEmail(email);
}

//imprimir

static void imprimir(Scanner sc) {
    System.out.print("CPF: ");
    String cpf = sc.nextLine();

    Pessoa p = buscar(cpf);

    if (p == null) {
        System.out.println("CPF não cadastrado!");
    } else {
        p.imprimir();
    }
}

//imprimir todos

static void imprimirTodos() {
    for (Pessoa p : lista) {
        p.imprimir();
    }
}

//ordenar por nome

static void ordenar() {
    lista.sort(Comparator.comparing(Pessoa::getNome));
    System.out.println("Lista ordenada por nome!");
}

}