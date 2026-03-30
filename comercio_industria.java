import static java.lang.IO.*;

void main() {
    IO.print("Insira o consumo da residencia: ");
    int consumo = Integer.parseInt(readln());

    if(consumo <= 10){
        IO.print("O valor total a pagar: R$ 44,95");
    }else if(consumo <= 20){
        IO.print("O valor total a pagar: R$ " + String.format("%.2f", (consumo * 8.75)));
    }else if(consumo <= 50){
        IO.print("O valor total a pagar: R$ " + String.format("%.2f", (consumo * 16.76)));
    }else {
        IO.print("O valor total a pagar: R$ " + String.format("%.2f", (consumo * 17.46)));
    }
}