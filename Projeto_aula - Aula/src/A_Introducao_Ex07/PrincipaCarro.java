/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex07;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class PrincipaCarro {
    
    public static void main(String[] args){
        Carro carro = new Carro();
        
        JOptionPane.showMessageDialog(null,
                carro.Calc(
                Double.parseDouble(JOptionPane.showInputDialog("Informe o valor de fábrica do carro: ")),
                Double.parseDouble(JOptionPane.showInputDialog("Informe o percentual de lucro do distribuidr: ")),
                Double.parseDouble(JOptionPane.showInputDialog("Informe o percentual de impostos: ")
                )));
    }
}
