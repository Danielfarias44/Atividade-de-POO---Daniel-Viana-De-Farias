public class ProjetoAluno {
    public static void main(String[] args) {
    Aluno aluno1 = new Aluno("Daniel", 2025001, 8.5, 7.0);
    Aluno aluno2 = new Aluno("Bruno", 2025002, 6.0, 5.5);
     
    aluno2.setNotaAv2(5);

    aluno1.dados();
    aluno1.media();
    aluno1.aprovacao();

    aluno2.dados();
    aluno2.media();
    aluno2.aprovacao();
    }
}
