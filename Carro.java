public class Carro extends Veiculo {
    
    public Carro(String marca, String modelo, int ano) {

        super(marca, modelo, ano);  //<--- Chama o construtor da classe mãe que é Veiculo
    }


    //Polimorfismo substituindo o método ligar
    @Override       //<-- avisa o java que é nossa intenção
public void ligar() {
    System.out.println("Carro ligado com chave.");

}

}
