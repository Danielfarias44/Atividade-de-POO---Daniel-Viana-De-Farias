import java.util.Scanner;
public class Cliente {
    String cpf;
    String nome;
    String rg;

    void cadastro(){
        System.out.println("checando suas informações");
    }
    double carrinho(){
        int quantidade;
        Scanner ler = new Scanner(System.in);
        System.out.println("quantos livros você quer colocar no carrinho?");
        quantidade = ler.nextInt();
        System.out.println("foram adicionados " + quantidade + " livro(s) ao seu carrinho");
        return(quantidade);

    }
}
