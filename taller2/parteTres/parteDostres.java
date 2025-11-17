/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */

public class parteDostres {
    public static long caminos(int n, int m, long[][] memo) {
        if (n == 1 || m == 1) return 1;  // solo un camino
        if (memo[n][m] != 0) return memo[n][m];

        memo[n][m] = caminos(n - 1, m, memo) + caminos(n, m - 1, memo);
        return memo[n][m];
    }

    public static void main(String[] args) {
        int N = 5;
        int M = 4;

        long[][] memo = new long[N + 1][M + 1];

        System.out.println("Numero de caminos: " + caminos(N, M, memo));
    }
}

