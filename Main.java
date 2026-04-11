

public class Main {
    public static void main(String[] args) {

        System.out.println("=== ETAPA 1: Criando Biblioteca ===");
        Biblioteca biblioteca = new Biblioteca();

        System.out.println("\n=== ETAPA 2: Cadastrando Usuários ===");
        Usuario aluno = new Aluno(1, "Ana", "ana@email.com");
        Usuario professor = new Professor(2, "Carlos", "carlos@email.com");

        biblioteca.cadastrarUsuario(aluno);
        biblioteca.cadastrarUsuario(professor);

        System.out.println("\n=== ETAPA 3: Cadastrando Materiais ===");
        Material livro1 = new Livro(101, "Java Básico", "2020", 2, "Autor A");
        Material livro2 = new Livro(102, "Estruturas de Dados", "2021", 1, "Autor B");
        Material revista = new Revista(201, "Revista Tech", "2023", 1, "Edição 10");
        Material ebook = new Ebook(301, "POO em Java", "2022", 2, "PDF", 5.0);

        biblioteca.cadastrarMaterial(livro1);
        biblioteca.cadastrarMaterial(livro2);
        biblioteca.cadastrarMaterial(revista);
        biblioteca.cadastrarMaterial(ebook);

        System.out.println("\n=== ETAPA 4: Listando Usuários ===");
        biblioteca.listarUsuarios();

        System.out.println("\n=== ETAPA 4: Listando Materiais ===");
        biblioteca.listarMateriais();

        System.out.println("\n=== ETAPA 5: Empréstimos Válidos ===");
        biblioteca.realizarEmprestimo(1, 1, 101);
        biblioteca.realizarEmprestimo(2, 1, 102);
        biblioteca.realizarEmprestimo(3, 1, 201);
        biblioteca.realizarEmprestimo(4, 2, 301);

        System.out.println("\n=== ETAPA 6: Tentativa Inválida ===");
        biblioteca.realizarEmprestimo(5, 1, 301); // aluno já tem 3

        System.out.println("\n=== ETAPA 7: Empréstimos em Andamento ===");
        biblioteca.listarEmprestimosEmAndamento();

        System.out.println("\n=== ETAPA 8: Registrando Devoluções ===");

        Emprestimo e1 = biblioteca.buscarEmprestimo(1);
        Emprestimo e2 = biblioteca.buscarEmprestimo(2);

        e1.registrarDevolucao(e1.getDataPrevistaDevolucao().plusDays(2));

        e2.registrarDevolucao(e2.getDataPrevistaDevolucao());

        System.out.println("\n=== ETAPA 9: Multas ===");
        System.out.println("Multa empréstimo 1: R$ " + e1.calcularMulta());
        System.out.println("Multa empréstimo 2: R$ " + e2.calcularMulta());

        System.out.println("\n=== ETAPA 10: Estado Final ===");

        System.out.println("\nMateriais atualizados:");
        biblioteca.listarMateriais();

        System.out.println("\nEmpréstimos finalizados:");
        biblioteca.listarEmprestimosFinalizados();

        System.out.println("\nEmpréstimos em andamento:");
        biblioteca.listarEmprestimosEmAndamento();
    }
}