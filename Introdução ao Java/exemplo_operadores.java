
import java.util.Scanner; //importandoa a classe scanner (pega tudo que tem escrito no scanner e importa para usá-las no código).

class exemplo_operadores {

    public static void main(String[] args) {
        int A;
        int B;

        Scanner s = new Scanner(System.in); // Variável para ler informações do terminal (entrada de dados).

        System.out.println("informe os valores inteiros para: ");
        System.out.println("A: ");
        A = s.nextInt();
        System.out.println("B: ");
        B = s.nextInt();

        System.out.println("Resultados das operacoes entre A e B:");

        A = 5;
        System.out.println("A: " + A);

        B = 10;
        System.out.println("B: " + B);

        int adicao;
        adicao = A + B;
        System.out.println("Adicao: " + adicao);

        int subtracao;
        subtracao = A - B;
        System.out.println("Subtracao: " + subtracao);

        int multiplicacao;
        multiplicacao = A * B;
        System.out.println("Multiplicacao: " + multiplicacao);

        double divisao;
        divisao = A / B;
        System.out.println("Divisao: " + divisao);

        double resto_divisao;
        resto_divisao = A % B;
        System.out.println("Resto da divisao: " + resto_divisao);

        System.out.println("Resultados das operacoes Relacionais entre A e B:");
        System.out.println("A: " + A + "\nB: " + B);
        System.out.println("A < B: " + (A < B));

        // criar as variáveis para cada tipo primitivo, peça ao usuário os valores, armazene nas variáveis e depois mostre na tela os valores informados pelo usuário:
        int ex_inteiro;
        char ex_char;

        System.out.print("Informe um valor inteiro: ");
        ex_inteiro = s.nextInt();
        System.out.println("Valor informado: " + ex_inteiro);

        System.out.println("Informe uma Letra: ");
        ex_char = s.next().charAt(6);
        System.out.println("Letra Informada: " + ex_char);

    }

}
