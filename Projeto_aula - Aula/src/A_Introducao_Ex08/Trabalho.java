/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex08;

/**
 *
 * @author Aluno
 */
public class Trabalho {
    private double hour, Sl_min, Sl_F, Sl_B, im;
    
    public String CalcuHour(double hour, double Sl_min){
        this.hour = hour;
        this.Sl_min = Sl_min;
        
        this.Sl_B = this.hour*(this.Sl_min/2);
        this.im = this.Sl_B*0.03;
        
        this.Sl_F = this.Sl_B - this.im;
        
        return "O salário a receber é: R$"+this.Sl_F;
    }
}
