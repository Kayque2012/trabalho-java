import entities.Tarefa;
import java.util.ArrayList;
import java.util.Scanner;
import services.TarefasServices;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Tarefa> listaDeTarefas = new ArrayList();
        TarefasServices servicos = new TarefasServices();

        while(true) {
            System.out.println("\nO que você quer fazer?");
            System.out.println("1 - adicionar nova tarefa");
            System.out.println("2 - ver todas as tarefas");
            System.out.println("3 - marcar tarefa como concluída");
            System.out.println("4 - desmarcar tarefa");
            System.out.println("5 - remover tarefa");
            System.out.println("6 - sair");
            System.out.print("Digite o número da opção: ");
            int opcao = scan.nextInt();
            scan.nextLine();
            switch (opcao) {
                case 1:
                    servicos.adicionarTarefa(scan, listaDeTarefas);
                    break;
                case 2:
                    servicos.listarTarefas(listaDeTarefas);
                    break;
                case 3:
                    servicos.marcarTarefa(scan, listaDeTarefas);
                    break;
                case 4:
                    servicos.desmarcarTarefa(scan, listaDeTarefas);
                    break;
                case 5:
                    servicos.removerTarefa(scan, listaDeTarefas);
                    break;
                case 6:
                    System.out.println("Programa finalizado.");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
