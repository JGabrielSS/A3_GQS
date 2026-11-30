package br.com.ibmr.A3_GQS.model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CarroTest {

    @Test
    public void CarroTestLigarMotor() {
        String modelo1 = "Uno Mille";
        String modelo2 = "Ka";
        String modelo3 = "Cerato";

        Carro carro1 = new Carro("Fiat", modelo1, 2020, false, 0);
        Carro carro2 = new Carro("Ford", modelo2, 2018, true, 0);
        Carro carro3 = new Carro("Kia", modelo3, 2019, true, 60);

        System.out.println(carro1.situacaoMotor());
        System.out.println(carro2.situacaoMotor());
        System.out.println(carro3.situacaoMotor());

        assertEquals("O motor do " + modelo1 + " foi ligado agora.", carro1.ligarMotor());
        assertEquals("O motor do " + modelo2 + " já estava ligado.", carro2.ligarMotor());
        assertEquals("O motor do " + modelo3 + " já estava ligado.", carro3.ligarMotor());
    }
    
    @Test
    public void CarroTestDesligarMotor() {
    	String modelo1 = "Uno Mille";
        String modelo2 = "Ka";
        String modelo3 = "Cerato";

        Carro carro1 = new Carro("Fiat", modelo1, 2020, false, 0);
        Carro carro2 = new Carro("Ford", modelo2, 2018, true, 0);
        Carro carro3 = new Carro("Kia", modelo3, 2019, true, 60);

        System.out.println(carro1.situacaoMotor());
        System.out.println(carro2.situacaoMotor());
        System.out.println(carro3.situacaoMotor());
    	
        assertEquals("O motor do " + modelo1 + " já estava desligado.", carro1.desligarMotor());
        assertEquals("O motor do " + modelo2 + " foi desligado agora.", carro2.desligarMotor());
        assertEquals("ATENÇÃO: O motor do " + modelo3 + " não foi desligado pois o carro está em movimento.", carro3.desligarMotor());
    }
    
    @Test
    public void CarroTestAcelerar() {
    	String modelo1 = "Uno Mille";
        String modelo2 = "Ka";
        String modelo3 = "Cerato";

        Carro carro1 = new Carro("Fiat", modelo1, 2020, false, 0);
        Carro carro2 = new Carro("Ford", modelo2, 2018, true, 0);
        Carro carro3 = new Carro("Kia", modelo3, 2019, true, 60);

        System.out.println(carro1.situacaoMotor());
        System.out.println(carro2.situacaoMotor());
        System.out.println(carro3.situacaoMotor());
    
        assertEquals(modelo1 + " --> ATENÇÃO: Não é possível acelerar com o motor desligado!",
                carro1.acelerar(20));
        assertEquals(modelo2 + " --> ACELEROU!!! Velocidade atual: " + 20 + " Km/h.",
                carro2.acelerar(20));
        assertEquals(modelo3 + " --> ACELEROU!!! Velocidade atual: " + 80 + " Km/h.",
                carro3.acelerar(20));
    }
    
    @Test
    public void CarroTestFrear() {
    	String modelo1 = "Uno Mille";
        String modelo2 = "Ka";
        String modelo3 = "Cerato";
        String modelo4 = "Gol";

        Carro carro1 = new Carro("Fiat", modelo1, 2020, false, 0);
        Carro carro2 = new Carro("Ford", modelo2, 2018, true, 0);
        Carro carro3 = new Carro("Kia", modelo3, 2019, true, 60);
        Carro carro4 = new Carro("VW", modelo4, 2018, true, 30);

        System.out.println(carro1.situacaoMotor());
        System.out.println(carro2.situacaoMotor());
        System.out.println(carro3.situacaoMotor());
        System.out.println(carro4.situacaoMotor());
        
        assertEquals(modelo1 + " --> ATENÇÃO: O motor está desligado! O carro já está parado!",
                carro1.frear(40));
        assertEquals(modelo2 + " --> ATENÇÃO: O carro já está parado!",
                carro2.frear(40));
        assertEquals(modelo3 + " --> FREOU!!! Velocidade atual: " + 20 + " km/h.",
                carro3.frear(40));
        assertEquals(modelo4 + " --> FREOU!!! O carro está PARADO!",
                carro4.frear(40));        
    }
}
