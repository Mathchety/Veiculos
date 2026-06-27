package Fabrica.Motos;

import Fabrica.Veiculo;

public class Moto extends Veiculo {
    private int potencia;
    public Moto(String marca, String modelo, String cor, int ano, int potencia) {
        super(marca, modelo, cor, ano);
        this.potencia = potencia;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public void anunciar(){
        System.out.println("Moto: "+getMarca()+" "+getModelo()+", "+getCor()+", ano "+ getAno()+", "+getPotencia()+" cavalos");
    }
}
