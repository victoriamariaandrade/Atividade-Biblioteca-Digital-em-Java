import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo implements Exibivel, CalculavelMulta {

    private int id;
    private Usuario usuario;
    private Material material;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataRealDevolucao;

    public Emprestimo(int id, Usuario usuario, Material material, LocalDate dataEmprestimo) {
        this.id = id;
        this.usuario = usuario;
        this.material = material;
        this.dataEmprestimo = dataEmprestimo;

        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(usuario.getPrazoDevolucaoDias());

        material.reduzirQuantidade();
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Material getMaterial() {
        return material;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataRealDevolucao() {
        return dataRealDevolucao;
    }

    public void registrarDevolucao(LocalDate dataDevolucao) {
        if (this.dataRealDevolucao != null) {
            System.out.println("Erro: empréstimo já foi devolvido.");
            return;
        } 
        this.dataRealDevolucao = dataDevolucao;
        material.aumentarQuantidade();
    }

    public boolean estaFinalizado() {
        return dataRealDevolucao != null;
    }

    public long calcularDiasAtraso() {
        if (dataRealDevolucao == null) {
            return 0;
        }

        long dias = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataRealDevolucao);
        
        return Math.max(dias, 0);
    }

    @Override
    public double calcularMulta() {
        long diasAtraso = calcularDiasAtraso();
        return diasAtraso * usuario.getValorMultaDiaria();
    }

    @Override
    public String exibirResumo() {
        return "ID: " + id +
               ", Usuário: " + usuario.getNome() +
               ", Material: " + material.getTitulo() +
               ", Data Empréstimo: " + dataEmprestimo +
               ", Data Prevista: " + dataPrevistaDevolucao +
               ", Data Devolução: " + (dataRealDevolucao != null ? dataRealDevolucao : "Pendente") +
               ", Multa: " + calcularMulta();
    }
}