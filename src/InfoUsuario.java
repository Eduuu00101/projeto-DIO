import java.util.Scanner;

public class InfoUsuario extends  ContaBancaria{

    Scanner digitar = new Scanner(System.in);


    public  void digitarDados(){

        //Agencia
        System.out.println("Agencia: ");
        agencia = digitar.nextInt();

        digitar.nextLine();

        //numeor da conta
        System.out.println("Numero da conta: ");
        numeroDaCOnta = digitar.nextInt();

        digitar.nextLine();

        //Nome do cliente

        System.out.println("Nome do cliente: ");
        nomeDoCliente = digitar.nextLine();
        //digitar.nextLine();

        //mostrar informacoes
        System.out.println("Obrigado por se cadastrar! Aqio está suas informações");
        System.out.println("Nome: "+nomeDoCliente);
        System.out.println("Agencia: "+agencia);
        System.out.println("Numero da conta: "+numeroDaCOnta);
        System.out.println("Saldo total: "+saldoDaConta);


    }
    //metodo para saber se usuario quer continuar ou não
    public String Quercontinuar(){
        System.out.println("Deseja continuar? S/N");
        digitar.nextLine();
        return Quercontinuar();
    }


}
