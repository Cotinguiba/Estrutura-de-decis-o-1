import static java.lang.IO.*;

void main() {
    IO.print("Digite o primeiro numero: ");
    float num1 = Float.parseFloat(readln());

    IO.print("Digite o segundo numero: ");
    float num2 = Float.parseFloat(readln());

    IO.println("Selecione o calculo a ser feito:");
    IO.println("1 Adição, 2 Subtração, 3 Multiplicação");
    IO.println("4 Divisão, 5 potência, 6 Raiz quadrada");
    IO.print("7 Número par ou impar: ");
    int calculo = Integer.parseInt(readln());


    switch (calculo){
        case 1: float resultado1 = num1 + num2;
        IO.println("Resultado = " + resultado1);
        break;

        case 2: float resultado2 = num1 - num2;
        IO.println("Resultado = " + resultado2);
        break;

        case 3: float resultado3 = num1 * num2;
        IO.println("Resultado = " + resultado3);
            break;

        case 4: if(num2 <= 0){
            IO.print("Impossivel dividir por 0");
        }else {
            float resultado4 = num1 / num2;
            IO.println("Resultado = " + resultado4);
        }break;

        case 5: double resultado5 = Math.pow(num1, num2);
        IO.println("Resultado = " + resultado5);

        case 6:if(num2 <= 0) {
            IO.print("Impossivel a raiz quadrada de 0");
        }else {
            double resultado6 = Math.sqrt(num1);
            IO.println("Resultado = " + resultado6);
        }break;

        case 7: float resultado7 = num1 + num2;
        if (resultado7 % 2 == 0){
            IO.print("PAR !");
        }else{
            IO.print("Impar!");
        }break;

        default: IO.print("Opção não listada a cima !");
            break;
    }
}