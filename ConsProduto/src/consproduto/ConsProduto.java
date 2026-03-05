
package consproduto;


public class ConsProduto {

    
    public static void main(String[] args) {

      Produto p1 = new Produto("Refrigerante", 12);
      
      p1.entradaEstoque(100);
      p1.saidaEstoque(70);
      p1.valorTotalEstoque();
      
    }
    
}
