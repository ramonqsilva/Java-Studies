void main() {
    int qtdVezes = 1;

    IO.println("Iniciando Loop While");
    while (qtdVezes <= 5) {
            if (qtdVezes == 1){
                System.out.println("Executando a " + qtdVezes + "º vez do looping de repetição");
            } else if (qtdVezes == 2) {
                System.out.println("Agora a " + qtdVezes + "º vez do looping de repetição");
            } else if (qtdVezes == 3){
                IO.println("A " + qtdVezes + "º vez");
            } else {
                IO.println(qtdVezes + "º vez");
            }
            qtdVezes++;
    }
    IO.println("Saída do laço While após executá-lo " + (qtdVezes - 1) + " vezes");
}
