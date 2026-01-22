import javax.swing.JOptionPane;

void main() {
    System.out.println("Entrada de Dados com JOptionPane");

    int idade = 0;
    String nome = "";

    //String resposta = (String) JOptionPane.showInputDialog(null,"Digite seu nome:", "Cadastro de Usuário", JOptionPane.QUESTION_MESSAGE, null, null, "Fulano");

    JOptionPane.showMessageDialog(null, "Olá!", "Verificação", 1);
    JOptionPane.showInputDialog(null, "Você é uma pessoa? (s/n)", "teste", JOptionPane.QUESTION_MESSAGE);

    String confirmacao = JOptionPane.showInputDialog(null, "Tem certeza?", "Verificação", 2);

    if (confirmacao.equalsIgnoreCase("s")){
        JOptionPane.showMessageDialog(null, "Perfeito! ", "Verificação", 1);
        nome = JOptionPane.showInputDialog("Então me informe seu nome: ");
        idade = Integer.parseInt(JOptionPane.showInputDialog("Informe sua idade: "));
        JOptionPane.showMessageDialog(null,"A " + nome + " tem " + idade + " anos de idade.");
    } else {
        JOptionPane.showMessageDialog(null, "Bem que eu desconfiei.");
    }
}