public class Pessoa {

    private String nome;
    private int idade;
    private double altura;

    public Pessoa() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public class Juridica extends Pessoa {
    private int cnpj;
    
      public void PessoaJuridica(String nome, int idade, double altura, int cnpj) {
        super(nome, idade, altura);
        this.cnpj = cnpj;
    }

    public int getCnpj() { return cnpj; }

    public void setCnpj(int cnpj) {
        this.cnpj = cnpj;
    }
}

  public class PessoaFisica extends Pessoa {
    private int cpf;

    public void PessoaFisica(String nome, int idade, int altura, int cpf) {
     super(nome, idade, altura);
    this.cpf = cpf;
  }
  public int getCpf () { return cpf; }
  
  public void setCpf(int cpf) {
    this.cpf = cpf;
  }



}
}

