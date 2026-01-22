import java.util.Scanner;

void main() {
    System.out.println("Loop Do While (inicia antes de checar)");
    Scanner scan = new Scanner(System.in);

    int option;

    System.out.println("Iniciando Do While");
    do  {
        IO.println("1 - Start");
        IO.println("2 - Salvar");
        IO.println("3 - Configuração");
        IO.println("0 - Sair");

        IO.println("Escolha uma opção: ");
        option = scan.nextInt();

        switch (option) {
            case 1:
                IO.println("Iniciar");
                break;
            case 2:
                IO.println("Salvar");
                break;
            case 3:
                IO.println("Configurações");
                break;
            case 0:
                IO.println("Saindo...");
                break;
        }
    } while (option != 0);
        IO.println("Finalizado!");
}
