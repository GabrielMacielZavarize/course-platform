package br.edu.satc;

import java.time.LocalDate;
import java.util.UUID;

public class CertificadoHorasComplementares implements Certificado {
    public static final String TIPO = "Certificado de Horas Complementares";

    private final String codigo;
    private final Aluno aluno;
    private final Curso curso;
    private final LocalDate dataEmissao;

    public CertificadoHorasComplementares(Matricula matricula) {
        this.codigo = "HC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.aluno = matricula.getAluno();
        this.curso = matricula.getCurso();
        this.dataEmissao = matricula.getDataConclusao();
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public Aluno getAluno() {
        return aluno;
    }

    @Override
    public Curso getCurso() {
        return curso;
    }

    @Override
    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    @Override
    public String formatar() {
        return "[" + TIPO + " - " + codigo + "] " + aluno.getNome() + " cumpriu "
                + curso.getCargaHorariaHoras() + " horas complementares no curso " + curso.getNome();
    }
}
