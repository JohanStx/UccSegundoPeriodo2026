package POO.juego;

import java.util.Random;

public class Personaje {

    // Atributos privados: solo se tocan con métodos
    private String nombre;
    private int puntosDeVida;

    // Rango del daño base (los hijos pueden verlos)
    protected final int MIN_DANO = 10;
    protected final int MAX_DANO = 30;

    // Constructor: todos empiezan con 100 de vida
    public Personaje(String nombre) {
    er    this.nombre = nombre;
        this.puntosDeVida = 100;
        
    }

    // Daño aleatorio entre 10 y 30
    protected int calcularDano() {
        Random rand = new Random();
        return rand.nextInt((MAX_DANO - MIN_DANO) + 1) + MIN_DANO;
    
    }

    public void atacar(Personaje oponente) {
        int dano = calcularDano();
        oponente.recibirDano(dano);
        System.out.println(nombre + " ataca a " + oponente.getNombre()
        + " y le quita " + dano + " de vida");

    }
                                                                    
    public void recibirDano(int dano) {                                                                     
        puntosDeVida = puntosDeVida - dano;                                                                      
            if (puntosDeVida < 0) {
                puntosDeVida = 0;
            }

    }
                                                                                                                                                                                                                                                                      
    public boolean estaVivo() {                                                                                                                                           
        return puntosDeVida > 0;

    }

                                                                                                                                                                                                            
    public String getNombre() {                                                                                                                                                                              
        return nombre;

    }

    public int getPuntosDeVida() {                                                                                                                                                                                                                     
        return puntosDeVida;
                                                                                                                                                                                                                                        
    }                                                                                                                                                                                                   
}