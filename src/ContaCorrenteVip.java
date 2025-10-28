
public class ContaCorrenteVip extends ContaCorrente{
    
    public ContaCorrenteVip(String conta, double deposito, double saque, double total) {
        super(conta, deposito, saque, total);
    }
    
    @Override
    public double Sacar(){
    
    if(valorTotal>valorSaque)    
    {  
    double novoValor;
    double taxa;
    taxa= valorSaque*0.001;
    novoValor = valorTotal - valorSaque;
    this.valorTotal = novoValor - taxa;
    return this.valorTotal;
    }
    return 0;
    }
       
    @Override
     public String toString() {
        
        return String.format("Valor Total : %.2f",Sacar());
                
        
    }
     
   @Override
   public void Depositar(){
    
    if(valorDeposito>0){
    
    double novoValor2;
    novoValor2 = valorTotal + valorDeposito;
    this.valorTotal = novoValor2;
     
    }
    
    }
    
}
