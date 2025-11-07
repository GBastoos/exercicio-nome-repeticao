import java.util.Scanner;

public class ExercicioRepeticao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Receber um nome do usuário
        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();

        //Receber um número positivo
        System.out.println("Agora digite um número inteiro positivo:");
        int num = scanner.nextInt();

        //Criando uma variável para armazenar o valor de num digitado e poder ser manipulado a vontade
        int numManipular = num;

        //Exibir de forma crescente
        System.out.println("Exibindo seu número escolhido a partir de zero, forma crescente!\n");
        for ( int contagem = 0; contagem <= numManipular; contagem++ ){
            System.out.println(contagem);
        }
        System.out.println(""); //Quebra de linha

        //Exibir de forma decrescente
        System.out.println("Exibindo seu número escolhido até zero, forma decrescente!\n");
        while (numManipular >= 0 ){
            System.out.println(numManipular);
            numManipular--;
        }
        System.out.println(""); //Quebra de linha

        //Verificação quantidade de letras do nome, e quantidade de vezes repetida
        System.out.println("Verificando a quantidade de letras no seu nome...\n");
        if (nome.length() > 6 ){
            //Usando for apenas para repetir a quantidade exata de vezes
            System.out.println("Nome com mais de 6 letras, repetindo ele " + num + " vezes:");
            for (int i = 0; i < num; i++){
                System.out.println(nome);
            }
        } else {
            System.out.println("Seu nome tem até 6 letras, exibindo apenas uma vez:");
            System.out.println(nome);
        }
    }
}
