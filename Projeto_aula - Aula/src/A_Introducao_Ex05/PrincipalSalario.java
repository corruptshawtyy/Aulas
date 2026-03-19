/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex05;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class PrincipalSalario {
    public static void main(String[] args){
       Salario salario = new Salario();
       
       JOptionPane.showMessageDialog(null,
               salario.calcularSalario(
               Double.parseDouble(
               JOptionPane.showInputDialog("Informe o Salário base: "))));
    }
}
