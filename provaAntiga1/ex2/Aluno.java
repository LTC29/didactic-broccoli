package ex2;

public class Aluno
{
    private String nome;
    private int numeroVotos;
    
    public Aluno(String nome){
        this.nome=nome;
        numeroVotos=0;
    }
    
    public String getNome(){ return nome; }
    public void setNome(String nome){ this.nome=nome; }
    public int getVotos(){ return numeroVotos; }
    public void addVoto(){ numeroVotos++; }
}