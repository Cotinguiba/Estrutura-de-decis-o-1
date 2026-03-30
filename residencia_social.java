import static java.lang.IO.*;

void main() {
    IO.print("Informe o consumo de agua da residência: ");
    int consumo = Integer.parseInt(readln());

    if(consumo <= 10 ){
        IO.print("Valor total a pagar: R$ 7,59");
    } else if (consumo <= 20) {
        IO.print("Valor total a pagar: R$ " + String.format("%.2f",(consumo * 1.31)));
    } else if (consumo <= 30) {
        IO.print("Valor total a pagar: R$" + String.format("%.2f",(consumo * 4.64)));
    } else if (consumo <= 50) {
        IO.print("Valor total a pagar: R$" + String.format("%.2f",(consumo * 6.62)));
    }else{
        IO.print("Valor total a pagar: R$" + String.format("%.2f",(consumo * 7.31)));
    }
}