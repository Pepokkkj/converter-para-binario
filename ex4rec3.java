import javax.swing.JOptionPane;
public class ex4rec3 {

    public static String converterParaBinario(int n) {

        /*
         * CONDIÇÃO DE PARADA:
         * Quando n for menor que 2 (0 ou 1),
         * ele já é o próprio valor em binário.
         * Portanto, retornamos seu valor convertido para String.
         */
        if (n < 2) {
            return String.valueOf(n);
        }

        /*
         * f(n) = f(n / 2) + (n % 2)
         * - Dividimos o número por 2
         * - Guardamos o resto da divisão (0 ou 1)
         */
        return converterParaBinario(n / 2) + String.valueOf(n % 2);
    }

    public static void main(String[] args) {

        int numero;

        // Validação: número inteiro entre 0 e 2000
        do {
            numero = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Digite um número inteiro entre 0 e 2000:")
            );

            if (numero < 0 || numero > 2000) {
                JOptionPane.showMessageDialog(null,
                        "Número inválido! Deve estar entre 0 e 2000.");
            }

        } while (numero < 0 || numero > 2000);

        String binario = converterParaBinario(numero);

        JOptionPane.showMessageDialog(null,
                "Número em binário: " + binario);
    }
}