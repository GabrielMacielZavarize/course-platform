package br.edu.satc;

public class NotificadorEmail implements ObservadorMatricula {
    @Override
    public void matriculaConcluida(Matricula matricula) {
        Aluno aluno = matricula.getAluno();
        Curso curso = matricula.getCurso();
        System.out.println(
                "Email enviado para " + aluno.getEmail()
                        + ": parabens, voce concluiu o curso " + curso.getNome());
    }
}
