/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labproject1_jaretdominguez;

import java.util.Scanner;

/**
 *
 * @author JARET DOMINGUEZ
 */
public class LabProject1_JaretDominguez {
    public static Scanner leer = new Scanner(System.in);
    public static String obstaculo = "";
    public static boolean caja = false;
    public static int steeb_i = 3, steeb_j = 13;
    public static String[][] mapa;
    public static boolean gameOver = false;
    public static int cajasRestantes = 0;

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
     
        mapa = generarMatriz(null);
        contarCajas();
        printMatriz(mapa);

        while (!gameOver && cajasRestantes > 0) {

            System.out.println("Ingrese comando (U,D,L,R,F): ");
            String cmd = leer.nextLine().trim().toUpperCase();

            ejecutarComando(cmd);
            printMatriz(mapa);
        }

        if (cajasRestantes == 0) {
            System.out.println("FELICIDADES Steeb entrego todas las cajas ");
        } else {
            System.out.println("GAME OVER");
        }
    }

    public static void printMatriz(String[][] matriz) {
        System.out.println("");
        for (int i = 0; i < 24; i++) {
            for (int j = 0; j < 24; j++) {
                String s = matriz[i][j];

                if (s.equals("/") || s.equals("-") || s.equals("|") || s.equals("\\")) {
                    System.out.print("[" + "\u001B[32m" + s + "\u001B[0m" + "]");//verde
                } else if (s.equals("O") || s.equals("o") || s.equals("0") || s.equals("^") || s.equals("X")) {
                    System.out.print("[" + "\u001B[31m" + s + "\u001B[0m" + "]");//rojo
                } else if (s.equals("D") || s.equals("H") || s.equals("L") || s.equals("S") || s.equals("!S")
                        || s.equals("DS") || s.equals("HS") || s.equals("LS")) {
                    System.out.print("[" + "\u001B[33m" + s + "\u001B[0m" + "]");//amarillo
                } else if (s.equals("S") || s.equals("!S")) {
                    System.out.print("[" + "\u001B[36m" + s + "\u001B[0m" + "]");//turquesa
                } else if (!s.equals(" ")) {
                    System.out.print("[" + "\u001B[34m" + s + "\u001B[0m" + "]");//azul
                } else {
                    System.out.print("[ ]");
                }
            }
            System.out.println("");
        }
    }

    public static String[][] generarMatriz(String[][] mat) {
        mat = new String[24][24];

        int c = 2;

        // Inicializar matriz
        for (int i = 0; i < 24; i++) {
            for (int j = 0; j < 24; j++) {
                mat[i][j] = " ";
            }
        }

        int centro = 12;
        // Tronco
        mat[18 - c][centro] = "|";
        mat[19 - c][centro] = "|";
        mat[17 - c][centro - 1] = "|";
        mat[18 - c][centro - 1] = "|";
        mat[19 - c][centro - 1] = "|";

        for (int j = 4; j < 20; j++) {
            mat[16 - c][j] = "-";
            if ((j) == 8 || (j) == 12) {
                mat[16 - c][j] = " ";
            }
        }

        int con = 1;
        for (int i = 8; i < 16; i++) {

            mat[i - c][centro - con] = "/";
            mat[i - c][centro - 1 + con] = "\\";
            if ((i - c) == 7) {
                mat[i - c][centro - con] = " ";
            }
            con++;
        }
        for (int i = 20; i < 24; i++) {
            mat[1][i] = "X";
        }
        for (int i = 1; i < 4; i++) {
            for (int j = 1; j < 4; j++) {
                if (!((i == 1 || i == 2) && j == 2)) {
                    mat[i][j] = "X";
                }
            }
        }
        for (int i = 8; i < 11; i++) {
            for (int j = 22; j < 24; j++) {
                if (!((j == 21 || j == 22) && i == 9)) {
                    mat[i][j] = "X";
                }
            }
        }
        for (int i = 11; i < 13; i++) {
            for (int j = 1; j < 4; j++) {
                if (!((j == 21 || j == 22) && i == 9)) {
                    mat[i][j] = "X";
                }
            }
        }
        mat[21][3] = "X";
        mat[20][3] = "X";
        mat[21][4] = "X";
        mat[19][20] = "X";
        mat[19][21] = "X";
        mat[18][21] = "X";

        mat[9 - c][centro] = "O";
        mat[10 - c][centro - 1] = "j";
        mat[10 - c][centro + 1] = " ";
        mat[11 - c][centro - 2] = "o";
        mat[11 - c][centro] = " ";
        mat[11 - c][centro + 2] = "j";
        mat[12 - c][centro - 3] = "0";
        mat[12 - c][centro - 1] = "j";
        mat[12 - c][centro + 1] = " ";
        mat[12 - c][centro + 3] = "j";
        mat[13 - c][centro - 4] = "^";
        mat[13 - c][centro - 2] = "^";
        mat[13 - c][centro] = "o";
        mat[13 - c][centro + 2] = "o";
        mat[14 - c][centro - 5] = "O";
        mat[14 - c][centro - 3] = "j";
        mat[14 - c][centro - 1] = "O";
        mat[14 - c][centro + 1] = "^";
        mat[15 - c][centro - 6] = "0";
        mat[15 - c][centro - 2] = "o";
        mat[15 - c][centro] = "j";
        mat[15 - c][centro + 2] = "O";
        mat[15 - c][centro + 4] = "0";

        mat[2][2] = "D";
        mat[0][23] = "H";
        mat[12][2] = "L";
        mat[9][22] = "D";
        mat[20][4] = "H";
        mat[18][20] = "L";
        mat[3][13] = "S";

        return mat;
    }

    public static void ejecutarComando(String Usuario) {

        int nuevoi = steeb_i;
        int nuevoj = steeb_j;

        if (Usuario.equals("U")) {
            nuevoi--;
        } else if (Usuario.equals("D")) {
            nuevoi++;
        } else if (Usuario.equals("L")) {
            nuevoj--;
        } else if (Usuario.equals("R")) {
            nuevoj++;
        } else if (Usuario.equals("F")) {
            accionCaja();
            return;
        } else {
            return;
        }

        moverSteeb(nuevoi, nuevoj);
    }

    public static void moverSteeb(int nuevoi, int nuevoj) {

        if (nuevoi < 0 || nuevoi >= 24 || nuevoj < 0 || nuevoj >= 24) {
            return;
        }

        String destino = mapa[nuevoi][nuevoj];

        if (esObstaculo(destino)) {
            System.out.println("GAME OVER ");
            gameOver = true;
            return;
        }

        if (obstaculo.equals("")) {
            mapa[steeb_i][steeb_j] = " ";
        } else {
            mapa[steeb_i][steeb_j] = obstaculo;
            obstaculo = "";
        }

        if (destino.equals("D") || destino.equals("H") || destino.equals("L")) {
            obstaculo = destino;
        }

        steeb_i = nuevoi;
        steeb_j = nuevoj;

        if (caja) {
            mapa[steeb_i][steeb_j] = "!S";
        } else {
            mapa[steeb_i][steeb_j] = "S";
        }
    }

    public static void accionCaja() {

        if (!caja) {
            for (int[] d : new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}}) {
                int ni = steeb_i + d[0];
                int nj = steeb_j + d[1];

                if (ni >= 0 && ni < 24 && nj >= 0 && nj < 24
                        && mapa[ni][nj].equals("j")) {

                    mapa[ni][nj] = " ";
                    caja = true;
                    mapa[steeb_i][steeb_j] = "!S";
                    return;
                }
            }
        } else {
            if (obstaculo.equals("D") || obstaculo.equals("H") || obstaculo.equals("L")) {
                caja = false;
                cajasRestantes--;
                mapa[steeb_i][steeb_j] = "S";
            }
        }
    }

    public static void contarCajas() {
        for (int i = 0; i < 24; i++) {
            for (int j = 0; j < 24; j++) {
                if (mapa[i][j].equals("j")) {
                    cajasRestantes++;
                }
            }
        }
    }

    public static boolean esObstaculo(String s) {
        return s.equals("o") || s.equals("O") || s.equals("0") || s.equals("^")
                || s.equals("X") || s.equals("/") || s.equals("\\") || s.equals("|")
                || s.equals("-");
    }

}
