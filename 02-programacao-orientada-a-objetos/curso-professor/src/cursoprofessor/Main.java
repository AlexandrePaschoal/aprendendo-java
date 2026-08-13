package cursoprofessor;

import cursoprofessor.Curso;
import cursoprofessor.Professor;

public class Main {

    public static void main(String[] args) {
        Professor prof = new Professor("Carlos");
        Curso curso = new Curso("POO");
        System.out.println("A aula de "+ prof.getNome() +" é do curso "+ curso.getCurso());
    }

}
