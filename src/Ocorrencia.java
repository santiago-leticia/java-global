public abstract class Ocorrencia extends chamado implements Riscos{
    private String descricao;
    private  String tipo;



    public Ocorrencia(String nome, String cpf, String descricao, String tipo) {
        super(nome, cpf);
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    @Override
    public String descricaodoocorrido() {
        return  "descrição:"+ descricao;
    }

    @Override
    public String tipodeocorrencia() {
        return "Tipo de ocorrencia: "+ tipo;
    }

}
