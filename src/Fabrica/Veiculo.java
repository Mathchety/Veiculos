package Fabrica;

public abstract class Veiculo {
    private String marca;
    private String modelo;
    private String cor;
    private int ano;

    private int velocidade;

    public Veiculo(String marca, String modelo, String cor, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public void acelerar(int aceleracao){
        this.setVelocidade(getVelocidade()+ aceleracao);
        System.out.println("O "+getModelo()+" "+getCor()+" acelerou a "+getVelocidade()+"km/h");
    }

    public void acelerar(){
        this.setVelocidade(getVelocidade()+25);
        System.out.println("O "+getModelo()+" "+getCor()+" acelerou a "+getVelocidade()+"km/h");
    }

    public void freiar(){
        this.setVelocidade(getVelocidade()-25);
        System.out.println("O " + getModelo() +" "+getCor()+" freiou e está a " + getVelocidade() + "km/h");
    }

    public void freiar(int frenagem){
        if(getVelocidade()<frenagem){
            setVelocidade(0);
        }
        else {
            this.setVelocidade(getVelocidade() - frenagem);
        }
        System.out.println("O " + getModelo()+" "+getCor()+" freiou e está a " + getVelocidade() + "km/h");
    }
}
