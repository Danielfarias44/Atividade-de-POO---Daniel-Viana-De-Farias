import java.util.Scanner;
public class Aluno {
    String nome;
    int matricula;
    double notaAv1;
    double notaAv2;

     public Aluno(String nome, int matricula, double notaAv1, double notaAv2) {
        this.nome = nome;
        this.matricula = matricula;
        this.notaAv1 = notaAv1;
        this.notaAv2 = notaAv2;
     }

    public void dados(){
        System.out.println("seu nome é: " + nome);
        System.out.println("sua matricula é: " + matricula);
        System.out.println("sua nota da primeira avaliação é: " + notaAv1);
        System.out.println("sua nota da segunda avaliação é:" + notaAv2);
        System.out.println("Sua Média é:" + media());
    }
    public double media(){
        return (notaAv1 + notaAv2) / 2;


    }
    public void aprovacao(){
        double calcmedia = media();
        if (calcmedia >= 7){
            System.out.println("aprovado");
        } else if (calcmedia < 7){
            System.out.println("reprovado");
        } else {
            System.out.println("esse resultado não é possível");
        }
    }
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public int getMatricula() {
        return matricula;
    }
    
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    
    public double getNotaAv1() {
        return notaAv1;
    }
    
    public void setNotaAv1(double notaAv1) {
        this.notaAv1 = notaAv1;
    }
    
    public double getNotaAv2() {
        return notaAv2;
    }
    
    public void setNotaAv2(double notaAv2) {
        this.notaAv2 = notaAv2;
    }

    
}
