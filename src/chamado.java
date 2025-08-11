public abstract class chamado implements Riscos {
    private String nome;
    private String cpf;

    public chamado() {
    }

    public chamado(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }



    public  abstract void salvamentoautomatico(String cpf, String nome);


    public abstract String tipodeocorrencia();
    public abstract String descricaodoocorrido();

    public  abstract void tostring();

}
