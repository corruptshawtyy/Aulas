/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex06;

/**
 *
 * @author Aluno
 */
public class Calculos {
    private int n1, n2, resultado;
    private String op;
    
    public String calcular(String op, int n1, int n2){
        this.n1 = n1;
        this.n2 = n2;
        this.op = op;
        
        if(this.op.equalsIgnoreCase("A")){
            this.resultado = (n1 + n2);
        }
        else{
            if(this.op.equalsIgnoreCase("S")){
                this.resultado = (n1 - n2);
            }
            else{
                if(this.op.equalsIgnoreCase("M")){
                   this.resultado = (n1 * n2);
                }
                else{
                    if(this.op.equalsIgnoreCase("D")){
                        this.resultado = (n1 / n2);
                    }
                    else{
                        this.op = "Nenhuma opreação selecionada";
                        return this.op; 
                    }
                }
            }
        }
        return "Resultado: "+this.resultado;
    }
}
