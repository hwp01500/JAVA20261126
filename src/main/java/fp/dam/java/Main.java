package fp.dam.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    static String  m1(String  a) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> b = new ArrayList<>();
        System.out.print("Ingresa la cadena: ");
        String c1 = scanner.nextLine();
        System.out.print("Ingresa la subcadena: ");
        String c2 = scanner.nextLine();
        if (c2.contains(c1)) {
            b.add(c2);
        }
        scanner.close();
        return b.toString();
    }

    static String m2(String b) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> b1 = new ArrayList<>();
        String regex = "(.)\\1+";
        Pattern ex = Pattern.compile(regex);
        System.out.println("Ingresa la cadena: ");
        String d1 = scanner.nextLine();
        System.out.print("Ingresa la subcadena: ");
        String d2 = scanner.nextLine();
        Matcher ex2 = ex.matcher(d2);
        if (ex2.hasMatch()) {
            b1.add(d2);
        }
        scanner.close();
        return b1.toString();
    }

    static int [][] m3a(int [][] e) {
        Scanner scanner = new Scanner(System.in);
        int suma = 0;
        System.out.print("Ingresa el numero de filas: ");
        int f = scanner.nextInt();
        System.out.println("Ingresa el numero de columnas: ");
        int c = scanner.nextInt();
        e = new int[f][c];
        if (f < 3 || c < 3) {
            return null;
        }
        for (int i = 0; i < e.length; i++) {
            for (int j = 0; j < e[i].length; j++) {
                suma = e[i][j] + e[i][j];
                e[i][j] = suma;
            }
        }
        scanner.close();
        return e;
    }

    static int [][] m3b(int  d) {
        Random r = new Random();
        Scanner scanner = new Scanner(System.in);
        int f = 0;
        int c = 0;
        char s = '*';
        System.out.print("Ingresa un numero del 1 al 3: ");
        int n = scanner.nextInt();
        switch (n) {
            case 1:
                f += 8;
                c += 8;
                s += 10;
                break;
            case 2:
                f += 16;
                c += 16;
                s += 40;
            case 3:
                f += 16;
                c += 30;
                s += 99;
            default:
                return null;
        }
        int [][] m = new int[f][c];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j< m[i].length; j++) {

            }
        }
    }
}
