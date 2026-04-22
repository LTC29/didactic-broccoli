import java.util.ArrayList;

public class Condominio
{
    private String nome;
    private String endereco;
    private ArrayList<Despesa> despesas;
    private ArrayList<Pagamento> pagamentos;
    private ArrayList<Imovel> imoveis;
    //criar get set e construtor vazio
    
    public Condominio(){
        despesas = new ArrayList<>();
        pagamentos = new ArrayList<>();
        imoveis = new ArrayList<>();
    }
    
    public double valorCondominio(int mesAno){ //valor devido por imovel
        return SomaDespesas(mesAno) / TotalImoveis();
    }
    
    //public void Condominio(Imovel imovel, int mesAno){
    private double SomaDespesas(int mesAno){
        double soma = 0;
        for(Despesa d : despesas){
            if (d.getMesAno() == mesAno){
                soma+=d.getValor();
            }
        }
        return soma;
    }
    
    private double TotalImoveis(){
        return imoveis.size();
    }
    
    public void pagarCondominio(Imovel imovel, int mesAno){
        Pagamento pg = new Pagamento();
        pg.setMesAno(mesAno);
        pg.setImovel(imovel);
        pg.setCondominio(this);
        pg.setValorPago(valorCondominio(mesAno));
        
        pagamentos.add(pg);
    }
    
    public String relatorio(int mesAno){
        String saida = "Mes "+ mesAno +" \n";
        saida += imoveis.size()+" apartamentos" + "("+ totalImoveisPagos(mesAno)+ " pagos " + totalImoveisNaoPagos(mesAno) + " nao pagos";
        saida += "Valor arrecadado: R$ " + valorArrecadado(mesAno) + " Valor a ser pago: R$ " + valorInadimplente(mesAno);
        return saida;
    }
    
    private int totalImoveisPagos(int mesAno){
        int soma = 0;
        for (Pagamento pg : pagamentos){
            if(pg.getMesAno() == mesAno){
                soma++;
            }
        }   
        return soma;
    }
    
    private int totalImoveisNaoPagos(int mesAno){
        return imoveis.size() - totalImoveisPagos(mesAno);
    }
    
    private double valorArrecadado(int mesAno){
        return valorCondominio(mesAno) * totalImoveisPagos(mesAno);
    }
    
    private double valorInadimplente(int mesAno){
        return valorCondominio(mesAno) * totalImoveisNaoPagos(mesAno);
    }
}