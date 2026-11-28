/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AcessoDados;

public class SessaoUsuario {
    public static int cdUsuarioLogado = 0; //se ninguém está logado
    public static String strUsuarioLogado = null;

    public static boolean estaLogado() {
        return cdUsuarioLogado > 0;
    }

    public static void encerrar() {
        cdUsuarioLogado = 0;
        strUsuarioLogado = null;
    }
}
