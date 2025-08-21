package br.edu.ifsp.carlao2005;

import br.edu.ifsp.carlao2005.DAO.AlunoDAO;
import br.edu.ifsp.carlao2005.MODELO.Aluno;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AlunoDAO dao = new AlunoDAO();

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Excluir Aluno");
            System.out.println("3 - Alterar Aluno");
            System.out.println("4 - Buscar Aluno pelo Nome");
            System.out.println("5 - Listar Alunos (com status)");
            System.out.println("6 - Fim");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("RA: ");
                    String ra = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Nota 1: ");
                    BigDecimal n1 = sc.nextBigDecimal();
                    System.out.print("Nota 2: ");
                    BigDecimal n2 = sc.nextBigDecimal();
                    System.out.print("Nota 3: ");
                    BigDecimal n3 = sc.nextBigDecimal();

                    Aluno aluno = new Aluno(nome, ra, email, n1, n2, n3);
                    dao.salvar(aluno);
                }
                case 2 -> {
                    System.out.print("ID do aluno a excluir: ");
                    Long id = sc.nextLong();
                    dao.excluir(id);
                }
                case 3 -> {
                    System.out.print("ID do aluno a alterar: ");
                    Long id = sc.nextLong();
                    sc.nextLine();
                    List<Aluno> encontrados = dao.buscarPorNome("");
                    Aluno aluno = encontrados.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);

                    if (aluno != null) {
                        System.out.print("Novo nome: ");
                        aluno.setNome(sc.nextLine());
                        System.out.print("Novo RA: ");
                        aluno.setRa(sc.nextLine());
                        System.out.print("Novo Email: ");
                        aluno.setEmail(sc.nextLine());
                        System.out.print("Nova Nota 1: ");
                        aluno.setNota1(sc.nextBigDecimal());
                        System.out.print("Nova Nota 2: ");
                        aluno.setNota2(sc.nextBigDecimal());
                        System.out.print("Nova Nota 3: ");
                        aluno.setNota3(sc.nextBigDecimal());
                        dao.atualizar(aluno);
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                }
                case 4 -> {
                    System.out.print("Digite o nome: ");
                    String nomeBusca = sc.nextLine();
                    List<Aluno> lista = dao.buscarPorNome(nomeBusca);

                    if (lista.isEmpty()) {
                        System.out.println("Aluno não encontrado!");
                    } else {
                        lista.forEach(System.out::println);
                    }
                }
                case 5 -> {
                    List<Aluno> lista = dao.listarTodos();
                    lista.forEach(System.out::println);
                }
                case 6 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 6);

        sc.close();
    }
}
