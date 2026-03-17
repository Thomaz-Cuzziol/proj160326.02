package org.example;

import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int valorBuscar = 25;
        buscar(valorBuscar);

    }


    private static void buscar(int valorBuscar) {

        int[] raiz = {20,40};
        int[] folhaEsquerda = {5,10,15};
        int[] folhaMeio = {20,25,30};
        int[] folhaDireita = {40,45,50};

        System.out.println("Buscando " + valorBuscar);
        System.out.println("Valor Procurado: " + valorBuscar);
        System.out.println();

        System.out.println("1. olhando a raiz: [ 20|40]");

        int[] folhaEscolhida = new int[0];
        if (valorBuscar < raiz[0])
        {
            System.out.println("2, como" + valorBuscar + "< 20. vamos para a folha esquerda");
            folhaEscolhida = folhaEsquerda;
            System.out.println();
        }
        else if (valorBuscar >= raiz[0] && valorBuscar < raiz[1]){
            System.out.println("2. como 20<=" + valorBuscar + "< 40 " +
                    ",vamos para a folha no meio");
            folhaEscolhida = folhaMeio;
            System.out.println("3. descendo para a folha [20,25,30] ");
        }
        else
        {
            System.out.println("2, como " + valorBuscar + ">=40" +
                    ",vamos para a folha no direita");
            folhaDireita = folhaDireita;
            System.out.println("3, descendo para a folha [30,45,50] ");
        }
        System.out.println();

        boolean encontrou = false;

        for (int i = 0;  i < folhaEscolhida.length ;i++)
        {
            System.out.println("4, verificando valor: " + folhaEscolhida[i]);
            if (folhaEscolhida[i] == valorBuscar)
            {

                encontrou = true;
                System.out.println("5. valor encontrado");
                break;
            }

        }
            if (!encontrou)
            {
                System.out.println("5. valor nao encontrado");

            }
    }

}