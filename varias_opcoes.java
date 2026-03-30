import static java.lang.IO.*;

void main() {
    IO.print("Informe de 1 a 3 para selecionar a opção, digite 4 se deseja sair: ");
    int numero = Integer.parseInt(readln());

    String opcao = switch (numero) {
        case 1 -> "Você selecionou a opção 1";
        case 2 -> "Você selecionou a opção 2";
        case 3 -> "Você selecionou a opção 3";
        case 4 -> "Você selecionou sair";
        default -> "Opção inválida!!!";
    };
    IO.println(opcao);
    IO.print("Fim do programa!");
}

