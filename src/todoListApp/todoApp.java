package todoListApp;

import java.util.ArrayList;
import java.util.Scanner;

public class todoApp {
    private static ArrayList<Task> tarefas = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha;

        do{
            System.out.println("---Lista de Tarefas---");
            System.out.println("1. Adicionar Tarefa");
            System.out.println("2.Visualizar Tarefas");
            System.out.println("3. Finalizar programa");
            System.out.println("1. Digite sua Escolha:");
            escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case 1: 
                adicionarTarefa(scanner);

                break;

                case 2:
                visualizarTarefa();

                break;

                case 0:
                System.out.println("Tchau Tchau!");
                    
                    break;
            
                default:
                    System.out.println("Escolha inválida");
                    break;
            }
        } while(escolha != 0);

    }

    private static void adicionarTarefa(Scanner scanner){
        System.out.println("Adicione uma tarefa:");
        String descricao = scanner.nextLine();
        tarefas.add(new Task(descricao));
        System.out.println("Tarefa Adicionada.");

    }

    private static void visualizarTarefa(){
        if(tarefas.isEmpty()){
            System.out.println("Nenhuma tarefa encontrada.");
        }else{
            for(int i=0; i<tarefas.size(); i++)
                System.out.println((i+1) + ". " + tarefas.get(i));{
            }
        }
    }
}
