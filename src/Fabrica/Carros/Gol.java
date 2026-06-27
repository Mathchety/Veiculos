package Fabrica.Carros;

public class Gol extends Carro {
    public Gol(String marca, String modelo, String cor, int ano, int portas) {
        super(marca, modelo, cor, ano, portas);
    }

    public Gol(String marca, String modelo, String cor, int ano) {
        super(marca, modelo, cor, ano);
    }

    @Override
    public void acelerar(){
        this.setVelocidade(getVelocidade()+30);
        System.out.println("O "+getModelo()+" "+getCor()+" acelerou a "+getVelocidade()+"km/h");
    }

    @Override
    public void freiar(){
        if(getVelocidade()<30){
            setVelocidade(0);
        }
        else {
            this.setVelocidade(getVelocidade() - 30);
        }
        System.out.println("O " + getModelo()+" "+getCor()+" freiou e está a " + getVelocidade() + "km/h");
    }
}
