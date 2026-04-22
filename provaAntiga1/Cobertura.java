
public class Cobertura extends Imovel
{
    private boolean duplex, triplex;
    
    public Cobertura(){
        super(0,0,"");
    }
    
    public double valorVenal(){
        if(triplex){
            return (metrosQuadrados*1000)*3;
        } else if(duplex){
            return (metrosQuadrados*1000)*2;
        } else {
            return (metrosQuadrados*1000);
        }
    
    }
}