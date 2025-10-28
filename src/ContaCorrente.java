
public class ContaCorrente {
    
    
    
    //Atributo
    private String numeroConta;
    double valorDeposito;
    double valorSaque;
    double valorTotal;
    
    
    //Constuctor
    public ContaCorrente(String conta, double deposito,double saque, double total)
             {
        
        this.numeroConta =conta;
        this.valorDeposito= deposito;
        this.valorSaque = saque;
        this.valorTotal = total;
       
    }
    
    public double getValorDeposito(){
    
    return this.valorDeposito;
    }
    
    public void setValorDeposito(double deposito){
    
      this.valorDeposito = deposito;
    
    }
    
     public String getNumeroConta() {
        return this.numeroConta;
    }
    
    public void setNumeroConta(String conta) {
        this.numeroConta = conta;
    }  
    
    public double getValorSaque(){
    
         return this.valorSaque;
    }
    
    public void setValorSaque(double saque){
    
       this.valorSaque=saque;
    }
    
    public double getValorTotal(){
      
         return this.valorTotal;
    }
    
    public void setValorTotal(double total){
    
        this.valorTotal = total;    
    }
    
    @Override
    public String toString() {
        
        return String.format("Valor Total : %.2f",Sacar());
                
        
    }
    public void Depositar(){
    
    if(valorDeposito>0){
    
    double novoValor2;
    novoValor2 = valorTotal + valorDeposito;
    this.valorTotal = novoValor2;
     
    }
    
    }
    
    
    public double Sacar(){
    
    if(valorTotal>valorSaque)    
    {  
    double novoValor;
    double taxa;
    taxa= valorSaque*0.005;
    novoValor = valorTotal - valorSaque;
    this.valorTotal = novoValor - taxa;
    return this.valorTotal;
    }
    return 0;
    }
    
}
