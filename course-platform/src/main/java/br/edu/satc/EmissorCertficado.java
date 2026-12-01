package br.edu.satc;

public class EmissorCertificado implements ObservadorMatricula {
    private final CriadorCertificado criador;
    private Certificado certificado;

    public EmissorCertificado(CriadorCertificado criador) {
        this.criador = criador;
    }

    public Certificado getCertificado() {
        return certificado;
    }

    @Override
    public void matriculaConcluida(Matricula matricula) {
        certificado = criador.emitirCertificado(matricula);
        System.out.println("Certificado emitido: " + certificado.formatar());
    }
}