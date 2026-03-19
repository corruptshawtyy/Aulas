/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex07;

/**
 *
 * @author Aluno
 */
public class Carro {
    private double car, ld, im, v_f;
    
    public String Calc(double car, double ld, double im){
        this.car = car;
        
        this.ld = (ld/100)*this.car;
        this.im = (im/100)*this.car;
        this.v_f = (this.car + this.ld) + this.im;
        
        return "O valor final do carro é: " + this.v_f +
               "\nlucro do distribuidor: " + this.ld +
               "\nimposto: "+ this.im;
    }
}
