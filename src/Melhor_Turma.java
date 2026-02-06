import java.util.Scanner;

public class Melhor_Turma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("----------------------");
        System.out.println("        ESCOLA        ");
        System.out.println("----------------------");
        int cont = 1;
        System.out.println("Quantos alunos a turma tem: ");
        int aluno = scanner.nextInt();
        double Maior_Nota = 0;
        String Melhor_aluno = "";


        while (cont <= aluno){

            System.out.println("ALUNO: " + cont);
            System.out.println("Nome do aluno");
            String nome = scanner.next();
            System.out.println("Digite sua nota: ");
            double nota = scanner.nextDouble();

            if (nota > Maior_Nota){
                Maior_Nota = nota;
                Melhor_aluno = nome;
            }
            cont ++;

        }
        System.out.println("O melhor aprveitamento foi: " + Melhor_aluno + " Com a nota: " + Maior_Nota);




    }
}
