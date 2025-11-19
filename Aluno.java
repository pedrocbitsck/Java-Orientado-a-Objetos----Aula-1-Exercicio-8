package Exercicio_8;

public class Aluno {
    
    String nome;
    int matricula;
    double[] notas; // array de notas
    
    double calcularMedia() {
        if (notas == null || notas.length == 0) {
            return 0.0;
        }
        double soma = 0;
        for (double n : notas) {
            soma += n;
        }
        return soma / notas.length;
    }
}
