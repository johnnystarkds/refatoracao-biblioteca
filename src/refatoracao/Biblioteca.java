package refatoracao;

import java.util.ArrayList;

public class Biblioteca {
    public ArrayList<Livro> livros = new ArrayList<>();
    public ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarLivro(String titulo, String autor, int ano) {
        Livro l = new Livro(titulo, autor, ano);
        livros.add(l);
    }

    private Livro buscarLivroDisponivel(String titulo) {
        for (Livro l : livros) {
            if (l.getTitulo().equals(titulo) && l.isDisponivel()) {
                return l;
            }
        }
        return null;
    }

    public void realizarEmprestimo(Usuario u, String tituloLivro) {
        Livro l = buscarLivroDisponivel(tituloLivro);

        if (l != null) {
            Emprestimo e = new Emprestimo(u, l, "10/09/2025");
            emprestimos.add(e);

            l.setDisponivel(false);

            System.out.println("Empréstimo realizado: " + u.getNome() + " pegou " + l.getTitulo());
        } else {
            System.out.println("Livro não disponível.");
        }
    }

    public void listarEmprestimos() {
        for (Emprestimo e : emprestimos) {
            System.out.println("Usuário: " + e.getUsuario().getNome() +
                    " - Livro: " + e.getLivro().getTitulo() +
                    " - Data: " + e.getData());
        }
    }

    public void relatorioLivros() {
        for (Livro l : livros) {
            System.out.println(l.getTitulo() + " - " + l.getAutor() + " (" + l.getAno() + ")");
        }
    }
}