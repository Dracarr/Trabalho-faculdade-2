
public class Veiculo {  // oque vai definir o molde para qualquer veiculo basicamente



        private String marca;
        private String modelo;          // <---- (Atributos) e são privados pois protegem os dados (encapsulamento)
        private int ano;                // só a própria classe Veiculo pode mexer neles
    
public Veiculo(String marca, String modelo, int ano) { //<--- (Construtor)  Método que constroi o objetivo

        this.marca = marca;     
        this.modelo = modelo;           //<---Parametro recebido
        this.ano = ano;
}

public void ligar() {               //<--Metodo de ligar
System.out.println("Veículo ligado.");
}





public void mostrarInfo() {         //<-- Método que mostra dados do veiculo
                                    //ele pode acessar os atributos privados pois esta dentro da propia classe Veiculo
    System.out.println("--- Informações do Veículo ---");
    System.out.println("Marca: " + this.marca);
    System.out.println("Modelo: " + this.modelo);
    System.out.println("Ano: " + this.ano);

}

// --- (GETTERS E SETTERS) Métodos para acessar e modificar os atributos privados respeitando o encapsulamento


public String getMarca() {   //<--Getter da marca
    return this.marca;
}

public void setMarca(String marca) {  //<--Setter de marca
    this.marca = marca;       //<-- Novo valor para marca
}

public String getModelo() {
    return this.modelo;
}

public void setModelo(String modelo) {
    this.modelo = modelo;
}

public int getAno() {
        return this.ano;

}

public void setAno(int ano) {
        this.ano = ano;
}




}







