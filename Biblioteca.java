import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Usuario> usuarios;
    private List<Material> materiais;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        usuarios = new ArrayList<>();
        materiais = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void cadastrarMaterial(Material material) {
        materiais.add(material);
    }

    public Usuario buscarUsuario(int codigo) {
        for (Usuario u : usuarios) {
            if (u.getCodigo() == codigo) {
                return u;
            }
        }
        return null;
    }

    public Material buscarMaterial(int codigo) {
        for (Material m : materiais) {
            if (m.getCodigo() == codigo) {
                return m;
            }
        }
        return null;
    }

    public Emprestimo buscarEmprestimo(int id) {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public Emprestimo realizarEmprestimo(int idEmprestimo, int codigoUsuario, int codigoMaterial) {

        Usuario usuario = buscarUsuario(codigoUsuario);
        if (usuario == null) {
            System.out.println("Usuário não encontrado");
            return null;
        }

        Material material = buscarMaterial(codigoMaterial);
        if (material == null) {
            System.out.println("Material não encontrado");
            return null;
        }

        if (!material.estaDisponivel()) {
            System.out.println("Material sem estoque disponível");
            return null;
        }

        int ativos = contarEmprestimosAtivosUsuario(usuario);
        if (ativos >= usuario.getLimiteEmprestimos()) {
            System.out.println("O " + usuario.getTipoUsuario() + "(a) " +  usuario.getNome() + " atingiu o limite de empréstimos " + usuario.getLimiteEmprestimos());
            return null;
        }

        Emprestimo emprestimo = new Emprestimo(
                idEmprestimo,
                usuario,
                material,
                java.time.LocalDate.now()
        );

        emprestimos.add(emprestimo);

        System.out.println("Empréstimo realizado com sucesso!");

        return emprestimo;
    }

    // 🔹 REGISTRAR DEVOLUÇÃO

    public void registrarDevolucao(int idEmprestimo) {
        Emprestimo e = buscarEmprestimo(idEmprestimo);

        if (e == null) {
            System.out.println("Empréstimo não encontrado");
            return;
        }

        if (e.estaFinalizado()) {
            System.out.println("Empréstimo já finalizado");
            return;
        }

        e.registrarDevolucao(java.time.LocalDate.now());

        System.out.println("Devolução registrada!");
        System.out.println("Multa: R$ " + e.calcularMulta());
    }

    // 🔹 CONTAR EMPRÉSTIMOS ATIVOS

    public int contarEmprestimosAtivosUsuario(Usuario usuario) {
        int count = 0;

        for (Emprestimo e : emprestimos) {
            if (e.getUsuario().equals(usuario) && !e.estaFinalizado()) {
                count++;
            }
        }

        return count;
    }


    public void listarUsuarios() {
        for (Usuario u : usuarios) {
            System.out.println(u.exibirResumo());
        }
    }

    public void listarMateriais() {
        for (Material m : materiais) {
            System.out.println(m.exibirResumo());
        }
    }

    public void listarEmprestimosEmAndamento() {
        for (Emprestimo e : emprestimos) {
            if (!e.estaFinalizado()) {
                System.out.println(e.exibirResumo());
            }
        }
    }

    public void listarEmprestimosFinalizados() {
        for (Emprestimo e : emprestimos) {
            if (e.estaFinalizado()) {
                System.out.println(e.exibirResumo());
            }
        }
    }
}