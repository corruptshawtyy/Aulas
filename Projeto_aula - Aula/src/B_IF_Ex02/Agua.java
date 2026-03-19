/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex02;

/**
 *
 * @author Aluno
 */
public class Agua {
    private double agua;
    private String resposta;
    
    public String definir(double agua){
       this.agua = agua;
       
       if(this.agua<=10){
           this.resposta = "Rochosa";
       }
       else{
           if(this.agua>10 && this.agua<=40){
               this.resposta = "Firme";
           }
           else{
               if(this.agua>40 && this.agua<=80){
                   this.resposta = "Pantanosa";
               }
               else{
                   this.resposta = "Quantidade de água invalida";
               }
           }
       }
       return this.resposta;
    }
    
}
