/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex06;

/**
 *
 * @author Aluno
 */
public class PesInf {
    private double pe, pol, jar, mil;
    
    public String calcularPes(double pe){
        
        this.pe = pe;
        
        this.pol = this.pe* 12;
        this.jar = this.pe/3;
        this.mil = this.jar/1760;
        
        return "O resultado de " + this.pe + " pes" + 
                "\nem polegadas: " + this.pol + 
                "\nem jardas: " + this.jar + 
                "\nem milhas: " + this.mil;
    }
}
