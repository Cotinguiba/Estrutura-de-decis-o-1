import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    IO.println("M = Matutino");
    IO.println("V = Vespertino");
    IO.println("N = Noturno");
    IO.print("Em qual turno voce estuda ?: ");
    char turno = scanner.next().charAt(0);

    switch (turno){
        case 'M':
            IO.print("Bom Dia!");
            break;
        case 'V':
            IO.print("Boa Tarde!");
            break;
        case 'N':
            IO.print("Boa Noite!");
            break;
        default:
            IO.print("Valor Inválido!");
            break;
    };
}