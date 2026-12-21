C:\Users\gio40\OneDrive\Desktopimport java.util.Scanner; // Importa a classe Scanner para leitura de dados do teclado

public class PortaEletronica{

    // Scanner para capturar entrada do usuário
    private static Scanner scanner = new Scanner(System.in);

    // Variável que armazenará a senha digitada
    static int senha;

    // Senha correta que deve ser digitada
    static int tentativa = 4098069;

    public static void main(String[] args) {

        // Loop infinito até que a senha correta seja digitada
        while (true) {
            try {
                System.out.print("Digite a senha: ");

                // Lê a senha digitada pelo usuário
                senha = scanner.nextInt();

                // Verifica se a senha está correta
                if (senha == tentativa) {
                    System.out.println("Acesso Liberado");
                    break; // Sai do loop
                } else {
                    System.out.println("Acesso Negado. Tente novamente.");
                }

            } catch (Exception e) {
                // Caso o usuário digite algo que não seja número
                System.out.println("Erro: digite apenas números.");

                // Limpa o buffer do Scanner para evitar loop infinito
                scanner.nextLine();
            }
        }

        // Fecha o Scanner após o uso
        scanner.close();
    }
}