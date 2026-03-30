import static java.lang.IO.*;

void main() {
    IO.print("insira um numero de 1 a 7: ");
    int numero = Integer.parseInt(readln());

    String semana = switch (numero) {
        case 1 -> "Domingo";
        case 2 -> "Segunda";
        case 3 -> "Terça";
        case 4 -> "Quarta";
        case 5 -> "Quinta";
        case 6 -> "Sexta";
        case 7 -> "Sábado";
        default -> "Opção inválida !";
    };
    IO.print(semana);
}