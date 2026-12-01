package br.edu.satc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class EmissorCertificadoTest {
    @Test
    void emiteCertificadoDeHorasComplementaresQuandoMatriculaEConcluida() {
        Matricula matricula = new Matricula(
                new Aluno("Ana Souza", "ana@example.com", "+55 48 99999-1234"),
                new Curso("Java para iniciantes", "Fundamentos da linguagem", 40));
        EmissorCertificado emissor = new EmissorCertificado(new CriadorCertificadoHorasComplementares());
        matricula.adicionarObservador(emissor);

        matricula.concluirCurso();

        assertNotNull(emissor.getCertificado());
        assertEquals(CertificadoHorasComplementares.TIPO, emissor.getCertificado().getTipo());
    }
}