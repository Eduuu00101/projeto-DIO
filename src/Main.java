public class Main {
    public static void main(String[] args) {
        InfoUsuario usuario = new InfoUsuario();
        String resposta;
      do {
          usuario.saldoDaConta = 2500;
          usuario.digitarDados();

          resposta = usuario.Quercontinuar();

      }while (resposta.equalsIgnoreCase("S"));

      System.out.println("encerrando programa");
    }
}