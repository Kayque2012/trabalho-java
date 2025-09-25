package entities;

public class Tarefa {
    public String nome;
    public boolean isCompleted;

    public String toString() {
        return this.isCompleted ? "[X] " + this.nome : "[] " + this.nome;
    }
}
