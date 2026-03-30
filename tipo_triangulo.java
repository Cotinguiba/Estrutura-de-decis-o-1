import static java.lang.IO.*;

static void main(String[] args) {
    IO.print("Informe o valor do lado A do triangulo: ");
    float ladoA = Float.parseFloat(readln());

    IO.print("Informe o valor do lado B do triangulo: ");
    float ladoB = Float.parseFloat(readln());

    IO.print("Informe o valor do lado C do triangulo: ");
    float ladoC = Float.parseFloat(readln());

    if(ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA){
        IO.println("As medidas seguem a regra para a formação de um triângulo !");

        if(ladoA == ladoB && ladoB == ladoC){
            IO.println("Triângulo Equilátero");
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            IO.println("Triângulo Isósceles");
        } else{
            IO.println("Triângulo Escaleno");
        }
    }else{
        IO.println("As medidas não seguem a regra para a formação de um triângulo !");
    }
}