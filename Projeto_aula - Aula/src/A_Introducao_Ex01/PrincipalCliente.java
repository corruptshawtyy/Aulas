/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package A_Introducao_Ex01;
import javax.swing.JOptionPane;

/**
 *
 * @author Aluno
 */
public class PrincipalCliente {
    public static void main(String[] args){
        Cliente cliente = new Cliente();
        
        System.out.println("===== Chamando os métodos do objeto =====");

        cliente.Mostrar(JOptionPane.showInputDialog("Informe o nome do cliente:")
                , JOptionPane.showInputDialog("Informe o RG d cliente:"));
 //       cliente.Mostrar("Prof. André Gobbi", "11.111.111-1");
 //       cliente.Mostrar("Prof. Marcelo Murari", "22.222.222-2");
 //       cliente.mostrarNome("Prof. André Gobbi");
 //       cliente.mostrarNome("Prof. Marcelo Murari");
        System.out.println("===== Fim chamada aos métodos do Objeto =====");
    }
    
}
