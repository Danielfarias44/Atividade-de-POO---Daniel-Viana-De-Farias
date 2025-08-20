import java.util.Scanner;

public class ProjetoLivraria {
    public static void main(String[] args) {

        Livro obj1;
        Livro obj2 = new Livro();

        obj1 = new Livro();
        obj1.titulo = "Harry Potter e a pedra filosofal";
        obj1.numeropaginas = 304;
        obj1.anopublicacao = 1997;
        obj1.preco = 22.99;

        obj2.titulo = "Dom Casmurro";
        obj2.numeropaginas = 232;
        obj2.anopublicacao = 1899;
        obj2.preco = 24.90;

        Cliente homem1 = new Cliente();
        homem1.nome = "Daniel";
        homem1.cpf = "02302132130";
        homem1.rg = "0230102302";

         System.out.println("o seu nome é:" + homem1.nome);
         System.out.println("seu cpf é:" + homem1.cpf);
         System.out.println("o seu rg é:" + homem1.rg);

         homem1.carrinho();


        String escolha;
        Scanner ler = new Scanner(System.in);
        System.out.println("escreva qual numero de livro: (obj1 ou obj2)");
        escolha = ler.nextLine();
        if (escolha.equals("obj1")) {
            System.out.println("o nome do livro é:" + obj1.titulo);
            System.out.println("o numero de páginas é:" + obj1.numeropaginas);
            System.out.println("o ano de publicação é:" + obj1.anopublicacao);
            System.out.println("o preço é:" + obj1.preco);

        } else if (escolha.equals("obj2")){
            System.out.println("o nome do livro é: " + obj2.titulo);
            System.out.println("o numero de páginas é: " + obj2.numeropaginas);
            System.out.println("o ano de publicação é: " + obj2.anopublicacao);
            System.out.println("o preço é: " + obj2.preco);

        } else {
            System.out.println("esse livro não existe");
        }
        obj1.calcfrete("552335");
        }
}
