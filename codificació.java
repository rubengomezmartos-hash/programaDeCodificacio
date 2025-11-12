import java.util.Scanner;

public class codificació {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input;
        
        while (true) {
            System.out.print("Introduce un número (prefijos: 0b=binario, 0x=hexadecimal): ");
            input = sc.nextLine().trim();
            
            try {
                int base = detectarBase(input);
                int decimal = convertirADecimal(input, base);
                
                System.out.println("\n--- RESULTADOS ---");
                System.out.println("Decimal: " + decimal);
                System.out.println("Binario: " + decimalABinario(decimal));
                System.out.println("Hexadecimal: " + decimalAHexadecimal(decimal));
                break;
                
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Inténtalo de nuevo.\n");
            }
        }
        
        sc.close();
    }

    static int detectarBase(String numero) {
        if (numero.startsWith("0b")) return 2;
        else if (numero.startsWith("0x")) return 16;
        else return 10; // decimal por defecto
    }

    static int convertirADecimal(String numero, int base) {
        String valor = numero;
        if (base == 2) valor = numero.substring(2); // quitar "0b"
        if (base == 16) valor = numero.substring(2); // quitar "0x"

        int decimal = 0;
        int potencia = 1;

        for (int i = valor.length() - 1; i >= 0; i--) {
            char c = Character.toUpperCase(valor.charAt(i));
            int digito;

            if (Character.isDigit(c)) digito = c - '0';
            else if (base == 16 && c >= 'A' && c <= 'F') digito = 10 + (c - 'A');
            else throw new IllegalArgumentException("Carácter no válido para la base " + base);

            if (digito >= base)
                throw new IllegalArgumentException("Dígito fuera de rango para base " + base);

            decimal += digito * potencia;
            potencia *= base;
        }

        return decimal;
    }

    static String decimalABinario(int decimal) {
        if (decimal == 0) return "0b0";
        String binario = "";
        int n = decimal;
        while (n > 0) {
            binario = (n % 2) + binario;
            n /= 2;
        }
        return "0b" + binario;
    }

    static String decimalAHexadecimal(int decimal) {
        if (decimal == 0) return "0x0";
        String hexa = "";
        int n = decimal;
        char[] simbolos = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
        while (n > 0) {
            hexa = simbolos[n % 16] + hexa;
            n /= 16;
        }
        return "0x" + hexa;
    }
}
