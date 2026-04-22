package ex2;
import java.util.ArrayList;

public class Turma
{
    private ArrayList<Aluno> alunos;
    private Aluno representante;
    
    public Turma(){
        alunos = new ArrayList<>();
        representante = null;
    }
    
    public ArrayList<Aluno> getAlunos(){
        return alunos;
    }
    
    public void addAluno(Aluno a){
        alunos.add(a);
    }
    
    public Aluno getRepresentante(){
        return representante;
    }
    
    public Aluno resultadoVotacao(){
        Aluno ganhador = new Aluno("");
        for(Aluno a : alunos){
            if (a.getVotos()>ganhador.getVotos()){
                ganhador = a;
            }
        }
        representante = ganhador;
        return representante;    
    }
}