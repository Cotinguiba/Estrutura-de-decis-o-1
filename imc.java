import static java.lang.IO.*;

void main() {
    IO.print("Insira seu peso: ");
    float peso = Float.parseFloat(readln());

    IO.print("Insira sua altura: ");
    float altura = Float.parseFloat(readln());

    double imc = (peso / (Math.pow(altura, 2)));

    if (imc < 16){
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Magreza grave");
    } else if (imc < 17) {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Magreza moderada");
    } else if (imc < 18.5) {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Magreza leve");
    } else if (imc < 25) {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Saudável");
    } else if (imc < 30) {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Sobrepeso");
    } else if (imc < 35) {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Obesidade Grau I");
    } else if (imc < 40) {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Obesidade Grau II (severa)");
    } else {
        IO.print("IMC = " + String.format("%.0f", imc) + " Classificação: Obesidade Grau III (mórbida)");
    }
}