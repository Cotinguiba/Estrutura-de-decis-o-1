import static java.lang.IO.*;

void main() {
    IO.print("Insira o consumo da residência: ");
    int consumo = Integer.parseInt(readln());

    if(consumo <= 10){
        IO.print("Valor total a pagar: R$ 22,38");
    } else if (consumo <= 20) {
        IO.print("Valor total a pagar: R$ " + String.format("%.2f", (consumo * 3.5)));
    } else if (consumo <= 50) {
        IO.print("Valor total a pagar: R$ " + String.format("%.2f", (consumo * 8.75)));
    } else {
        IO.print("Valor total a pagar: R$ " + String.format("%.2f", (consumo * 9.64)));
    }
}