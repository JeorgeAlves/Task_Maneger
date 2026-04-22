/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taskmanager;

/**
 *
 * @author profj
 */
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TaskManager {

    private static ArrayList<Tarefa> tarefas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao = -1;

        while (opcao != 0) {

            exibirMenu();

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // limpar buffer

                switch (opcao) {
                    case 1:
                        criarTarefa();
                        break;
                    case 2:
                        listarTarefas();
                        break;
                    case 3:
                        concluirTarefa();
                        break;
                    case 4:
                        removerTarefa();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.nextLine(); // limpar entrada errada
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== TASK MANAGER ===");
        System.out.println("1 - Criar tarefa");
        System.out.println("2 - Listar tarefas");
        System.out.println("3 - Concluir tarefa");
        System.out.println("4 - Remover tarefa");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void criarTarefa() {
        System.out.print("Digite a descrição da tarefa: ");
        String descricao = scanner.nextLine();
        tarefas.add(new Tarefa(descricao));
        System.out.println("Tarefa criada com sucesso!");
    }

    private static void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        System.out.println("\n--- Lista de Tarefas ---");
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println(i + " - " + tarefas.get(i));
        }
    }

    private static void concluirTarefa() {
        listarTarefas();
        if (!tarefas.isEmpty()) {
            System.out.print("Digite o número da tarefa para concluir: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            try {
                tarefas.get(index).concluir();
                System.out.println("Tarefa concluída!");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Índice inválido!");
            }
        }
    }

    private static void removerTarefa() {
        listarTarefas();
        if (!tarefas.isEmpty()) {
            System.out.print("Digite o número da tarefa para remover: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            try {
                tarefas.remove(index);
                System.out.println("Tarefa removida!");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Índice inválido!");
            }
        }
    }
}
