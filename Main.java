package Exercicio_8;
public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Maria";
        aluno.matricula = 123;
        aluno.notas = new double[]{8.0, 7.5, 9.0};
        System.out.println("Média da aluna " + aluno.nome + ": " + aluno.calcularMedia());

        System.out.println("---------------------");
    }
}
