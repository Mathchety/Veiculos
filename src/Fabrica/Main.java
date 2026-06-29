package Fabrica;

import Fabrica.Carros.Carro;
import Fabrica.Carros.Gol;
import Fabrica.Carros.Onix;
import Fabrica.Motos.Moto;
import Fabrica.Motos.R15;

public class Main {
    public static void main(String[] args) {
        Carro golPrata = new Gol("Volkswagen", "Gol", "Prata", 2012, 4);
        Carro onixVermelho = new Onix("Chevrolet", "Onix", "Vermelho", 2015);
        Moto cg150 = new R15("Honda", "Cg150", "Vermelho", 2016, 150);

        golPrata.anunciar();
        onixVermelho.anunciar();
        cg150.anunciar();

        golPrata.acelerar();
        golPrata.acelerar(60);
        golPrata.freiar();
        golPrata.freiar(40);

        onixVermelho.acelerar();
        onixVermelho.acelerar(50);
        onixVermelho.freiar();
        onixVermelho.freiar(70);

        cg150.acelerar();
        cg150.acelerar(80);
        cg150.freiar();
        cg150.freiar();


    }
}
