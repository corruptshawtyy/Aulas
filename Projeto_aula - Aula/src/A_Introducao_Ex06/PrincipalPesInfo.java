/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex06;
import javax.swing.JOptionPane;

/**
 *
 * @author Aluno
 */
public class PrincipalPesInfo {
    public static void main(String[] args){
    
    PesInf pes = new PesInf();
    
    
    JOptionPane.showMessageDialog(null, 
            pes.calcularPes(
            Double.parseDouble(
            JOptionPane.showInputDialog("Informe a quantidade em pés: "))));
    
    
        
    
    }
    
}
