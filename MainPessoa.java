public class MainPessoa {

    public static void main(String[] args) {

    PessoaFisica pf = new PessoaFisica("Vyctor", 20, 190, 12312312345);
    PessoaJuridica pj = new PessoaJuridica("IFSUL", 10, 0, 987654321);

        System.out.println("Pessoa Física:");
        System.out.println("Nome: " + pf.getNome());
        System.out.println("Idade: " + pf.getIdade());
        System.out.println("Altura: " + pf.getAltura());
        System.out.println("CPF: " + pf.getCpf());

        System.out.println("\nPessoa Jurídica:");
        System.out.println("Nome: " + pj.getNome());
        System.out.println("Idade: " + pj.getIdade());
        System.out.println("Altura: " + pj.getAltura());
        System.out.println("CNPJ: " + pj.getCnpj());
    }
}
