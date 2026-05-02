public class Certificado {

    public void emitirCertificado(
        Aluno aluno,
        Curso curso
    ) {

        System.out.println(
            "Certificado emitido para "
            + aluno.getNome()
            + " no curso "
            + curso.getTitulo()
        );
    }
}