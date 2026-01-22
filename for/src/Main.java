void main() {
    IO.println("Loop For");
    /*
    1 - Define a variavel e valor inicial
    2 - Enquanto menor ou igual a X
    3 - Encremente +1
    */
    int total = 0;
    for (int i = 1; i <= 5; i++) {
      if (i == 1) {
        IO.println(total + " + " + i + " = " + i);
        total = total + 1;
      } else {
        IO.println((i - 1) + " + " + total + " = " + i);
      }
    }
}
