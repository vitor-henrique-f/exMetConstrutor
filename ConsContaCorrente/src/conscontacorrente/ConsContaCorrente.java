
package conscontacorrente;


public class ConsContaCorrente {

    
    public static void main(String[] args) {

     ContaCorrente conta1 = new ContaCorrente("Vitor", 0123);
     
     conta1.depositar(100);
     conta1.sacar(69);
     conta1.consultarSaldo();
    }
    
}
