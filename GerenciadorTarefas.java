import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorTarefas {

    public static void main(String[] args) {
        ArrayList<String> tarefas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("--- Sistema Simples de Gerenciamento de Tarefas ---");

        while (opcao != 4) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar tarefa");
            System.out.println("2. Visualizar tarefas");
            System.out.println("3. Remover tarefa (concluir)");
            System.out.println("4. Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("Digite a nova tarefa: ");
                        String tarefa = scanner.nextLine();
                        tarefas.add(tarefa);
                        System.out.println("Tarefa adicionada!");
                        break;
                    case 2:
                        System.out.println("\n--- Suas Tarefas ---");
                        if (tarefas.isEmpty()) {
                            System.out.println("Nenhuma tarefa pendente.");
                        } else {
                            for (int i = 0; i < tarefas.size(); i++) {
                                System.out.println((i + 1) + ". " + tarefas.get(i));
                            }
                        }
                        break;
                    case 3:
                        if (tarefas.isEmpty()) {
                            System.out.println("Nenhuma tarefa para remover.");
                        } else {
                            System.out.print("Digite o número da tarefa a ser removida: ");
                            int indice = Integer.parseInt(scanner.nextLine()) - 1;
                            if (indice >= 0 && indice < tarefas.size()) {
                                tarefas.remove(indice);
                                System.out.println("Tarefa removida!");
                            } else {
                                System.out.println("Número de tarefa inválido.");
                            }
                        }
                        break;
                    case 4:
                        System.out.println("Saindo do programa. Até mais!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido para a opção.");
            }
        }
        
        scanner.close();
    }
}