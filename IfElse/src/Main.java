import java.util.Scanner;

void main() {
    System.out.println("IF | Operadores Lógicos");
    Scanner scan = new Scanner(System.in);

    int idadeDocumento = 5;
    boolean cnh = false;

    if ((idadeDocumento >= 18) || (cnh == true)) {
        System.out.println("Liberado");
        } else if (idadeDocumento >= 12) {
            System.out.println("Bloqueado");
        } else {
            System.out.print("Quantos anos você têm?: ");
        }

    int idade = scan.nextInt();
    System.out.print("Têm CNH? (s/n): ");
    String carteiraHabilitacao = scan.next();

    if((idade >= 18) || (carteiraHabilitacao.equalsIgnoreCase("s"))){
        System.out.println("Ah, pode entrar");
        } else if (idade >= 12){
            System.out.println("Bem que desconfiei. Não vai entrar!");
        } else if (idade <= 11){
            System.out.println("É melhor você ir para casa.");
        }
}

