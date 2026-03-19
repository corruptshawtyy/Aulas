/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex05;

/**
 *
 * @author Aluno
 */
public class Triang{
    private double ladoA, ladoB, ladoC;
    private String resposta;
    
    public String calcular(double ladoA, double ladoB, double ladoC){
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
        
        if((this.ladoA + this.ladoB > this.ladoC) && (this.ladoA + this.ladoC > this.ladoB) && (this.ladoB + this.ladoC > this.ladoA)){
            if(this.ladoA == this.ladoB && this.ladoA == this.ladoC){
                this.resposta = "Triangulo equilátero";
            }
            else{
                if(this.ladoA == this.ladoB || this.ladoA == this.ladoC || this.ladoB == this.ladoC){
                    this.resposta = "Triangulo isóceles";
                }
                else{
                    if(this.ladoA != this.ladoB && this.ladoA != this.ladoC){
                        this.resposta = "Triangulo escaleno";
                    }
                }
            }
        }
        else{
            this.resposta = "Não é um triângulos já que não segue as condição de existência de um triângulo\na + b > c\na + c > b\nb + c > a ";
        }
        return this.resposta;
    }
    
}
