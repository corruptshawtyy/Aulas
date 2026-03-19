/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex05;

/**
 *
 * @author Aluno
 */
public class Salario {
    private double sal, sal_f, desc;
    
    public double calcularSalario(double sal){
        
        this.sal = sal;
        
        this.desc = this.sal * 0.10;
        this.sal_f = this.sal + 50 - this.desc;
        
        return this.sal_f;
    }
    
}
