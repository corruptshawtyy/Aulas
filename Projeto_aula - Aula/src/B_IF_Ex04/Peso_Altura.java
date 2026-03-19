/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex04;

/**
 *
 * @author Aluno
 */
public class Peso_Altura {
    private double peso, altura;
    private String classificacao; 
    
    public String entrar(double peso, double altura){
        this.peso = peso;
        this.altura = altura; 
        
        if(this.altura <= 1.20){
            if(this.peso <= 60){
                this.classificacao = "a";
            }
            else{
                if(this.peso > 60 && this.peso <= 90){
                    this.classificacao = "D";
                }      
                else{
                       if(this.peso >= 90){
                         this.classificacao = "G";
                        }
                    }
            }
            
        }
        else{
            if(this.altura > 1.20 && this.altura <= 1.70)
               if(this.peso <= 60){
                    this.classificacao = "B";
                }
            else{
                if(this.peso > 60 && this.peso <= 90){
                    this.classificacao = "E";
                }      
                else{
                       if(this.peso > 90){
                         this.classificacao = "H";
                        }
                    }
            }
            else{
                if(this.altura > 1.70){
                   if(this.peso <= 60){ 
                       this.classificacao = "C";
                   }
                   else{
                       if(this.peso > 60 && this.peso <= 90){
                           this.classificacao = "F";
                       }
                       else{
                            if(this.peso > 90){ 
                                this.classificacao = "I";
                            } 
                       }
                   }
                }
            }
        }
        return this.classificacao;
    }
} 
