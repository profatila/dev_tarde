import static java.lang.IO.*;

void main() {
     IO.print("Digite a nota 1: ");
     float n1 = Float.parseFloat(readln());

     IO.print("Digite a nota 2: ");
     float n2 = Float.parseFloat(readln());

    IO.print("Digite a nota 3: ");
    float n3 = Float.parseFloat(readln());

    IO.print("Digite a nota 4: ");
    float n4 = Float.parseFloat(readln());

    float mf = (n1 + n2 + n3 + n4) / 4;

    char conceito;
    String msg;

    if(mf <= 10.0 && mf >= 9){
        conceito = 'A';
    }
    else if(mf <= 8.9 && mf >= 7.5){
        conceito = 'B';
    }
    else if(mf <= 7.4 && mf >= 6.0){
        conceito = 'C';
    }
    else if(mf<= 5.9 && mf >= 4.0){
        conceito = 'D';
    }
    else {
        conceito = 'E';
    }

    if(conceito == 'A' || conceito == 'B' || conceito == 'C'){
        msg = "Aprovado";
    }
    else {
        msg = "Reprovado";
    }

    println("Nota 1 = " + String.format("%.2f", n1));
    println("Nota 2 = " + String.format("%.2f", n2));
    println("Nota 3 = " + String.format("%.2f", n3));
    println("Nota 4 = " + String.format("%.2f", n4));

    println("Média Final = " + String.format("%.2f", mf));
    println("Conceito = " + conceito);
    println("Resultado final: " + msg);
}