
public class Central extends Ocorrencia  implements Riscos{
    private String localizacaoatual;
    private int codigodolocal;
    private double velocidade;
    private int enderecobombeiros;

    public Central(String nome, String cpf, String descricao, String tipo, String localizacaoatual, int codigodolocal, double velocidade, int enderecobombeiros) {
        super(nome, cpf, descricao, tipo);
        this.localizacaoatual = localizacaoatual;
        this.codigodolocal = codigodolocal;
        this.velocidade = velocidade;
        this.enderecobombeiros = enderecobombeiros;
    }

    public String getLocalizacaoatual() {
        return localizacaoatual;
    }

    public void setLocalizacaoatual(String localizacaoatual) {
        this.localizacaoatual = localizacaoatual;
    }

    public int getCodigodolocal() {
        return codigodolocal;
    }

    public void setCodigodolocal(int codigodolocal) {
        this.codigodolocal = codigodolocal;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }

    public int getEnderecobombeiros() {
        return enderecobombeiros;
    }

    public void setEnderecobombeiros(int enderecobombeiros) {
        this.enderecobombeiros = enderecobombeiros;
    }

    public void estaemrisco(String a){
        if ("sim".equals(localizacaoatual)){
            System.out.println("Está em local de riscos");
        }
        else if ("não".equals(localizacaoatual)){
            System.out.println("Não esta em aréa de riscos, ");

        }

    }

    @Override
    public double demora() {
        return (codigodolocal-enderecobombeiros)/velocidade;
    }

    @Override
    public double demora(double c) {
        return getVelocidade();
    }

    @Override
    public void salvamentoautomatico(String cpf, String nome) {
        if (nome.equals(getNome())& cpf.equals(getCpf())){
            System.out.println("O seu chamado foi omitido, ajudar ja esta vindo");
        }
        else{
            System.out.println("Não esta em salvamento");
        }

    }


    @Override
    public void tostring() {
        System.out.println("Nome: "+ super.getNome());
        System.out.println("CPF: "+super.getCpf());
        System.out.println(descricaodoocorrido());
        System.out.println(tipodeocorrencia());
    }
}

