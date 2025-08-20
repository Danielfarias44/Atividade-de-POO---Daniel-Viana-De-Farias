public class Livro {
    String titulo;
   int numeropaginas;
   int anopublicacao;
   double preco;

   void cadastrar(){
    System.out.println("cadastrando no banco de dados...");
   }
   double calcfrete(String cep){
    System.out.println("calculando frete para o CEP: "+ cep);
    double valorFrete = 5;
    System.out.println("o valor do frete é : R$"+ valorFrete);
    return valorFrete;
   }
    
}
