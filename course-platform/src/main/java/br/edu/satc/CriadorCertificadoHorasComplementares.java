package br.edu.satc;

public class CriadorCertificadoHorasComplementares extends CriadorCertificado {

    @Override
    protected Certificado criarCertificado(Matricula matricula) {
        return new CertificadoHorasComplementares(matricula);
    }
}
