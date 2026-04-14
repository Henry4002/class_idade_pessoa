public class Main {

    public static void main(String[] args) {

        // Teste da classe IdadePessoa
        IdadePessoa pessoa = new IdadePessoa();
        pessoa.setNome("João");
        pessoa.setIdade(20);
        pessoa.verificarIdade();


        // Teste da classe Produto
        Produto produto = new Produto();
        produto.setNome("Notebook");
        produto.setPreco(3000.00);

        produto.aplicarDesconto(10); // 10% de desconto
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço com desconto: R$ " + produto.getPreco());


        // Teste da classe Aluno
        Aluno aluno = new Aluno();
        aluno.setNome("Maria");
        aluno.setNotas(new double[]{8.0, 7.5, 9.0});

        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Média: " + aluno.calcularMedia());


        // Teste da classe Livro
        Livro livro = new Livro();
        livro.setTitulo("Java para Iniciantes");
        livro.setAutor("Autor Exemplo");

        livro.exibirDetalhes();

        //Sim
    }
}
