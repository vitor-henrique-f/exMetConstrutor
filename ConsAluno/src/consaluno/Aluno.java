
package consaluno;


public class Aluno {
    
    private String nome;
    private double nota1;
    private double nota2;

    
    public Aluno(String nome, double nota1, double nota2){
    this.nome = nome;
    
        if (nota1 >= 0 && nota1 <= 10) {
            this.nota1 = nota1;
        } else {
            System.out.println("Nota inválida");
        }
        
        if (nota2 >= 0 && nota2 <= 10) {
            this.nota2 = nota2;
        } else {
            System.out.println("Nota inválida");
        }
    
    }
    
    public void setNome(String nome){
      this.nome = nome;
    }
    
    public String getNome(){
      System.out.println(nome);
        
      return nome;
    }
    
    public void setNota1(double nota1){
      if (nota1 >= 0 && nota1 <= 10) {
            this.nota1 = nota1;
        } else {
            System.out.println("Nota inválida");
        }
    }
    
    public double getNota1(){
        System.out.println(nota1);
    
        return nota1;
    }
    
    public void setNota2(double nota2){
      if (nota2 >= 0 && nota2 <= 10) {
            this.nota2 = nota2;
        } else {
          System.out.println("Nota inválida");
      }
    }
    
    public double getNota2(){
        System.out.println(nota2);
    
        return nota2;
    }
    
    public void calcularMedia(){
      nota2 = (nota1 += nota2) / 2;
      System.out.println("Sua média é " + nota2);
    }
    
    void verificarAprovacao(){
        if (nota2 >= 6) {
            System.out.println("Aprovado!");
        } else if (nota2 >= 5) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Reprovado!");
        }
    }
}
