public class Curso {

    private String titulo;
    private int cargaHoraria;
    private String professor;

    public Curso(
        String titulo,
        int cargaHoraria,
        String professor
    ) {
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
        this.professor = professor;
    }

    public void adicionarAula() {
        System.out.println(
            "Aula adicionada ao curso: "
            + titulo
        );
    }

    public void listarAlunos() {
        System.out.println(
            "Listando alunos do curso: "
            + titulo
        );
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }
}