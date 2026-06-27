package Fabrica.Carros;

import Fabrica.Veiculo;

public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, String cor, int ano) {
        super(marca, modelo, cor, ano);
        this.portas = 2;
    }
    public Carro(String marca, String modelo, String cor, int ano, int portas) {
        super(marca, modelo, cor, ano);
        if(portas>4){
            this.portas = 4;
        }
        else if(portas<2){
            this.portas = 2;
        }
        else{
            this.portas = portas;
        }
    }

    public int getPortas() {
        return portas;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }

    public void anunciar(){
        System.out.println("Carro: "+getMarca()+" "+getModelo()+", "+getCor()+", ano "+ getAno()+", "+getPortas()+" portas");
    }


}
