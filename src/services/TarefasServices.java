package services;

import entities.Tarefa;
import java.util.ArrayList;
import java.util.Scanner;

public class TarefasServices {
    public void adicionarTarefa(Scanner scan, ArrayList<Tarefa> listaDeTarefas) {
        System.out.println("Digite o nome da tarefa:");
        String nomeDaTarefa = scan.nextLine();
        Tarefa novaTarefa = new Tarefa();
        novaTarefa.nome = nomeDaTarefa;
        novaTarefa.isCompleted = false;
        listaDeTarefas.add(novaTarefa);
        System.out.println("Tarefa adicionada!");
    }

    public void listarTarefas(ArrayList<Tarefa> listaDeTarefas) {
        System.out.println("\n Lista de Tarefa");
        System.out.println(listaDeTarefas);
        System.out.println("--------------------------\n");
    }

    public void marcarTarefa(Scanner scan, ArrayList<Tarefa> listaDeTarefas) {
        this.listarTarefas(listaDeTarefas);
        System.out.println("Digite a posição da tarefa para marcar como concluída:");
        int posicao = scan.nextInt();
        scan.nextLine();
        if (posicao > 0 && posicao <= listaDeTarefas.size()) {
            Tarefa tarefa = (Tarefa)listaDeTarefas.get(posicao - 1);
            tarefa.isCompleted = true;
            System.out.println("Tarefa marcada!");
        } else {
            System.out.println("Posição inválida!");
        }

    }

    public void desmarcarTarefa(Scanner scan, ArrayList<Tarefa> listaDeTarefas) {
        this.listarTarefas(listaDeTarefas);
        System.out.println("Digite a POSIÇÃO da tarefa para desmarcar (1, 2, 3...):");
        int posicao = scan.nextInt();
        scan.nextLine();
        if (posicao > 0 && posicao <= listaDeTarefas.size()) {
            Tarefa tarefa = (Tarefa)listaDeTarefas.get(posicao - 1);
            tarefa.isCompleted = false;
            System.out.println("Tarefa desmarcada!");
        } else {
            System.out.println("Posição inválida!");
        }

    }

    public void removerTarefa(Scanner scan, ArrayList<Tarefa> listaDeTarefas) {
        this.listarTarefas(listaDeTarefas);
        System.out.println("Digite a posição da tarefa que deseja remover (1, 2, 3...):");
        int posicao = scan.nextInt();
        scan.nextLine();
        if (posicao > 0 && posicao <= listaDeTarefas.size()) {
            listaDeTarefas.remove(posicao - 1);
            System.out.println("Tarefa removida!");
        } else {
            System.out.println("Posição inválida!");
        }

    }
}
