public class Aluno extends Usuario{

    private static final double MULTA_DIARIA = 2.5;
    private static final int PRAZO_DEVOLUCAO = 7;
    private static final int LIMITE_MAX_EMPRESTIMOS = 3;
    private static final String TIPO_USUARIO = "Aluno";

    public Aluno( int codigo, String nome, String email){
        super(codigo, nome, email);
    }

    @Override
    public int getLimiteEmprestimos() {
        return LIMITE_MAX_EMPRESTIMOS;
    }

    @Override
    public int getPrazoDevolucaoDias() {
        return PRAZO_DEVOLUCAO;
    }

    @Override
    public double getValorMultaDiaria() {
        return MULTA_DIARIA;
    }

    @Override
    public String getTipoUsuario() {
        return TIPO_USUARIO;
    }
    
}
