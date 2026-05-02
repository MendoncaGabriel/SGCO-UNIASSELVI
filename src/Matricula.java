public class Matricula {

    private Aluno aluno;
    private Curso curso;
    private String dataMatricula;
    private String status;

    public Matricula(Aluno aluno, Curso curso) {
        this.aluno = aluno;
        this.curso = curso;
        this.status = "Ativa";
    }

    public void exibirDetalhes() {

        System.out.println(
            "Aluno: "
            + aluno.getNome()
        );

        System.out.println(
            "Curso: "
            + curso.getTitulo()
        );

        System.out.println(
            "Status: "
            + status
        );
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Curso getCurso() {
        return curso;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}