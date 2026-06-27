package Fabrica.Motos;

public class R15 extends Moto {
    public R15(String marca, String modelo, String cor, int ano, int potencia) {
        super(marca, modelo, cor, ano, potencia);
    }
    @Override
    public void acelerar(){
        this.setVelocidade(getVelocidade()+40);
        System.out.println("A "+getModelo()+" "+getCor()+" acelerou a "+getVelocidade()+"km/h");
    }
    @Override
    public void freiar(){
        this.setVelocidade(getVelocidade()-40);
        System.out.println("A " + getModelo() +" "+getCor()+" freiou e está a " + getVelocidade() + "km/h");
    }
}
