package main;

import domain.Aluno;
import domain.Local;
import domain.Professor;
import domain.Seminario;

public class GerenciadorDeSeminario {
    static void main() {
        Local local = new Local("Rua das laranjeiras");
        Aluno aluno = new Aluno("Luffy", 17);
        Professor professor = new Professor("Barba Branca", "Pirata");
        Aluno[] alunosParaSeminario = {aluno};
        Seminario seminario = new Seminario("Onde achar o one piece", alunosParaSeminario, local);
        Seminario[] seminariosDisponiveis = {seminario};
        professor.setSeminarios(seminariosDisponiveis);


        professor.print();
    }
}
