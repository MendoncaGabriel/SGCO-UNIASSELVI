public class Main {

    public static void main(String[] args) {

        Aluno aluno = new Aluno(
            "Gabriel Andrade",
            "12345678901",
            "gabriel@email.com"
        );

        Curso curso = new Curso(
            "Java Orientado a Objetos",
            40,
            "Professor Carlos"
        );

        aluno.realizarMatricula(curso);

        Certificado certificado = new Certificado();

        certificado.emitirCertificado(
            aluno,
            curso
        );
    }
}