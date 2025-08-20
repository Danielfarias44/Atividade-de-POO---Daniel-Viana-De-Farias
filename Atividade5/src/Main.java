public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("toyota", "corolla", 2022);
        Carro carro2 = new Carro("honda", "civic", 2020);
        
        carro1.mostrarInformacoes();
        carro1.ligar();
        System.out.println();
        
        carro2.mostrarInformacoes();
        carro2.ligar();
        System.out.println();
        
        carro2.setMarca("ford");
        carro2.setModelo("focus");
        carro2.setAno(2023);
        
        carro2.mostrarInformacoes();
        System.out.println();
        
        carro2.ligar();
    }
}