public class Main {
    
public static void main(String[] args) {
    System.out.println("### Iniciando Teste do Trabalho 01 ###");
    System.out.println();

    Veiculo meuCarro = new Carro("Ford", "Fiesta", 2020);

    Veiculo minhaMoto = new Moto("Honda", "CB 500", 2022);

    System.out.println("--- Teste do Polimorfismo (ligar()) ---");
    
    System.out.print("Carro: ");
    meuCarro.ligar();

    System.out.print("Moto: ");
        minhaMoto.ligar();

    System.out.println();

    System.out.println("--- Teste da Herança (mostrarInfo()) ---");

    System.out.println("Informações do Carro:");
        meuCarro.mostrarInfo();

    System.out.println();
    
    System.out.println("Informações da Moto:");
        minhaMoto.mostrarInfo();

        System.out.println();

    System.out.println("### Fim do Teste do Trabalho 01 ###");    

}



}