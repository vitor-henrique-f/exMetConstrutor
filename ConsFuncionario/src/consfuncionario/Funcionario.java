
package consfuncionario;


public class Funcionario {
    
   private String nome;
   private String cargo;
   private double salario;

   public Funcionario(String nome, String cargo, double salario){
     this.nome = nome;
     this.cargo = cargo;
     
       if (salario >= 0) {
           this.salario = salario;
       } else {
           System.out.println("Salário inválido");
       }
     
   }
   
   public void setNome(String nome){
     this.nome = nome;
   }
   
   public String getNome(){
       return nome;
   }
   
   public void setCargo(String cargo){
     this.cargo = cargo;
   }
   
   public String getCargo(){
       return cargo;
   }
   
   public void setSalario(double salario){
     if (salario >= 0) {
           this.salario = salario;
       } else {
           System.out.println("Salário inválido");
       }
   }
   
   public double getSalario(){
       return salario;
   }
   
   public void aumentarSalario(double percentual){
       if (percentual > 0 ) {
           salario += percentual;
       } else {
           System.out.println("Valor inválido");
       }
    }
   
   public void exibirDados(){
       System.out.println(nome);
       System.out.println("");
       System.out.println(cargo);
       System.out.println("");
       System.out.println(salario);
   }
   
}
