
public class Apartamento extends Imovel
{
    private int numeroQuartos;
    
    public Apartamento(){
        super(0,0,"");
    }
    
    public double valorVenal(){
        return (metrosQuadrados*1000) + (500*numeroQuartos);
    }
}