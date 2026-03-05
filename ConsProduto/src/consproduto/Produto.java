
package consproduto;


public class Produto {
    
    private String nome;
    private double preco;
    private int quantidade;
    
    public Produto(String nome, double preco){
      this.nome = nome;
        
      if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Valor inválido");
        }
        
      this.quantidade = 0;  
    }
    
    public void setNome(String nome){
      this.nome = nome;
    } 
    
    public String getNome(){
        System.out.println(nome);
        return nome;
    }
    
    public void setPreco(double preco){
      if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Valor inválido");
        }
    }
    
    public double getPreco(){
        System.out.println(preco);
        return preco;
    }
    
    public void setQuantidade(int quantidade){
      if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
          System.out.println("Quantidade inválida");
      }
    }
    
    public int getQuantidade(){
      return quantidade;
    }
    
    public void entradaEstoque(int valor){
      if (valor > 0) {
            quantidade += valor;
            System.out.println("Você estocou " + valor + " " + nome + "s");
        } else {
          System.out.println("Valor inválido");
      }
    }
    
    public void saidaEstoque(int valor){
      if (valor <= quantidade) {
          quantidade -= valor;  
          System.out.println("Houve uma saída de " + valor + " " + nome + "s");
        } else {
          System.out.println("Valor inválido");
      }
    }
    
    public void valorTotalEstoque(){
        System.out.println("O estoque atual é de " + quantidade + " " + nome + "s");
    }
    
}
