import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner scanner= new Scanner(System.in);
        System.out.print("Digite seu nome completo: ");
        String nome= scanner.nextLine();
        System.out.print("Informe seu cpf: ");
        String cpf= scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao=scanner.next();
        System.out.print("notificacao: ");
        String notificacao = scanner.next();
        System.out.println("O usuario está em uma aréa de perigo?");
        String localizacaoatual= scanner.next();

        System.out.println("Codigo da localização: ");
        int codigodolocal= scanner.nextInt();

        Central l = new Central(nome,cpf,descricao,notificacao,localizacaoatual, codigodolocal,3.5, 2131);


        l.tostring();
        l.salvamentoautomatico(cpf, nome);
        l.estaemrisco(localizacaoatual);

        System.out.println("Tempos até os bombeiros chegarem: "+l.demora());
        System.out.println("Velocidade: "+l.getVelocidade());










    }
}