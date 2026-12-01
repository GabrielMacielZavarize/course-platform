package br.edu.satc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CriadorCertificadoHorasComplementaresTest {
    @Test
    void emiteCertificadoDeHorasComplementares() {
        Aluno aluno = new Aluno("Ana Souza", "ana@example.com", "+55 48 99999-1234");
        Curso curso = new Curso("Java para iniciantes", "Fundamentos da linguagem", 40);
        Matricula matricula = new Matricula(aluno, curso);
        matricula.concluirCurso();

        CriadorCertificado criador = new CriadorCertificadoHorasComplementares();
        Certificado certificado = criador.emitirCertificado(matricula);

        assertEquals(CertificadoHorasComplementares.TIPO, certificado.getTipo());
        assertTrue(certificado.getCodigo().startsWith("HC-"));
        assertTrue(certificado.formatar().contains("Ana Souza"));
    }
}
