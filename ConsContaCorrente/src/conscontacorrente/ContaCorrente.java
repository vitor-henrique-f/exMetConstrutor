
package conscontacorrente;


public class ContaCorrente {
    
    private String titular;
    private int numero;
    private double saldo;
    
    public ContaCorrente(String titular, int numero){
    this.titular = titular;
    this.numero = numero;  
    this.saldo = 0;
    }
    
    public void setTitular(String titular){
      this.titular = titular;
    }
    
    public String getTitular(){
        System.out.println(titular);
        return titular;
    }
    
    public void setNumero(int numero){
      this.numero = numero;
    }
    
    public int getNumero(){
        System.out.println(numero);
        return numero;
    }
    
    public void setSaldo(double saldo){
        if (saldo >= 0 ) {
            this.saldo = saldo;
        } else {
            System.out.println("Valor inválido");
        }
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public void depositar(double valor){
        if (valor > 0 ) {
            saldo += valor;
            System.out.println("Você depositou R$" + valor);
        } else {
            System.out.println("Valor inválido");
        } 
    }
    
    public void sacar(double valor){
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Você sacou R$" + valor);
        } else {
            System.out.println("Valor inválido");
        }
    }
    
    public void consultarSaldo(){
        System.out.println("O seu saldo atual é de R$" + saldo);
    }
    
}
