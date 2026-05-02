public class Aluno {

    private String nome;
    private String cpf;
    private String email;

    public Aluno(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }

    public void realizarMatricula(Curso curso) {
        Matricula matricula = new Matricula(this, curso);

        System.out.println(
            "Matrícula realizada no curso: "
            + curso.getTitulo()
        );

        matricula.exibirDetalhes();
    }

    public void visualizarProgresso() {
        System.out.println(
            "Visualizando progresso do aluno: "
            + nome
        );
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {

        if (cpf.length() == 11) {
            this.cpf = cpf;
        } else {
            System.out.println("CPF inválido.");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}