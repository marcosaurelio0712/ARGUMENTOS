public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Digite um texto como argumento.");
            return;
        }

        String texto = String.join(" ", args);

        String[] palavras = texto.split("\\s+");

        int quantidadePalavras = palavras.length;
        int quantidadeVogais = 0;
        int palavrasPares = 0;
        int palavrasImpares = 0;

        for (String palavra : palavras) {

            int tamanho = palavra.length();

            if (tamanho % 2 == 0) {
                palavrasPares++;
            } else {
                palavrasImpares++;
            }

            for (char letra : palavra.toLowerCase().toCharArray()) {

                if (letra == 'a' ||
                    letra == 'e' ||
                    letra == 'i' ||
                    letra == 'o' ||
                    letra == 'u') {

                    quantidadeVogais++;
                }
            }
        }

        System.out.println("Quantidade de palavras: " + quantidadePalavras);
        System.out.println("Quantidade de vogais: " + quantidadeVogais);
        System.out.println("Palavras com letras pares: " + palavrasPares);
        System.out.println("Palavras com letras ímpares: " + palavrasImpares);
    }
}