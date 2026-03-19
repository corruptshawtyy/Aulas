/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex08;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class PrincipalTrabalho {
    public static void main(String[]args){
        Trabalho trabalho = new Trabalho();
        
        JOptionPane.showMessageDialog(null, 
                trabalho.CalcuHour(Double.parseDouble(
                JOptionPane.showInputDialog("Informe a quan C=8 tidade de horas trabalhadas: ")),
                Double.parseDouble(
                JOptionPane.showInputDialog("Informe o salário mínimo: "))
                ));
    }
}
