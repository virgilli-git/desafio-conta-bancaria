public class ContaTerminal {
    
    private int Numero;
    private String Agencia;
    private String nomeCliente;
    private Double Saldo;

    public ContaTerminal() {
        this.Numero = 0;
        this.Agencia = "";
        this.nomeCliente = "";
        this.Saldo = 0.0;
    }

    public void setNumero (int Numero){
        this.Numero = Numero;
    }

    public int getNumero (){
        return this.Numero;
    }

    public void setAgencia (String Agencia){
        this.Agencia = Agencia;
    }

    public String getAgencia (){
        return this.Agencia;
    }

    public void setNomeCliente (String nomeCliente){
        this.nomeCliente = nomeCliente;
    }

    public String getNomeCliente (){
        return this.nomeCliente;
    }

    public void setSaldo (Double Saldo){
        this.Saldo = Saldo;
    }

    public Double getSaldo (){
        return this.Saldo;
    }

}
