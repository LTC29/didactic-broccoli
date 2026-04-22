package ex2;
import java.util.Scanner;
import java.util.ArrayList;
public class Principal
{
    public static void main(String[] args){
        System.out.println("### Sistema de Votaçao ###");
        Scanner le = new Scanner(System.in);
        Turma tur = new Turma();
        tur.addAluno(new Aluno("Zezin"));
        tur.addAluno(new Aluno("Pedrin"));
        tur.addAluno(new Aluno("Gustin"));
        tur.addAluno(new Aluno("Jeffin"));
        tur.addAluno(new Aluno("Marquin"));
        for (Aluno a: tur.getAlunos()){
            System.out.println(a.getNome()+", qual seu voto?");
            imprimeNomes(tur.getAlunos());
            int voto = le.nextInt();
            tur.getAlunos().get(voto-1).addVoto(); //Turma->Lista de alunods-> Index do aluno -> Metodo addVoto;
        }
        
        System.out.println("Novo Representante: "+tur.resultadoVotacao().getNome());
    
    }
    
    
    public static void imprimeNomes(ArrayList<Aluno> alunos){
        int i=0;
        for(Aluno a: alunos){
            System.out.println((++i)+" - "+a.getNome());
        }
    }
}