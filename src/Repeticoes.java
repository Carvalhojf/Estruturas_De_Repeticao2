import java.util.Scanner;

public class Repeticoes {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Digite seu nome");
            String nome = sc.nextLine();

            int idade;

            do {
                System.out.println("Digite sua idade");
                while (!sc.hasNextInt()) {
                    sc.next();
                    System.out.println("Digite sua idade");
                }
                idade = sc.nextInt();
            } while (idade <= 0);

            for (int i = 0; i <= idade; i++) {
                System.out.print(i + (i < idade ? " " : "\n"));
            }
            for (int i = idade; i >= 0; i--) {
                System.out.print(i + (i > 0 ? " " : "\n"));
            }

            int repeticoes = (nome.length() > 6) ? idade : 1;
            for (int i = 0; i < repeticoes; i++) {
                System.out.println(nome);
            }

            sc.close();

        }

    }