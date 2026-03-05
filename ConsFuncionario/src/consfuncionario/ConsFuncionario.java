
package consfuncionario;

public class ConsFuncionario {

    
    public static void main(String[] args) {

     Funcionario f1 = new Funcionario("Vitor", "Programador", 3500);
     
     f1.aumentarSalario(1000);
     f1.exibirDados();
        
    }
    
}
