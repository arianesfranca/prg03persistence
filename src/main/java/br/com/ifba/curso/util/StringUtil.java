/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.util;

/**
 * Classe utilitária para validações de String.
 * Usada nas regras de negócio da camada Service.
 */
public class StringUtil {

    /**
     * Verifica se uma String é nula ou vazia.
     * @param texto String a ser verificada
     * @return true se for nula ou vazia
     */
    public static boolean isNuloOuVazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    /**
     * Verifica se uma String tem tamanho mínimo.
     * @param texto String a ser verificada
     * @param tamanhoMinimo Tamanho mínimo esperado
     * @return true se o tamanho for válido
     */
    public static boolean tamanhoMinimo(String texto, int tamanhoMinimo) {
        if (isNuloOuVazio(texto)) return false;
        return texto.trim().length() >= tamanhoMinimo;
    }

    /**
     * Verifica se uma String tem tamanho máximo.
     * @param texto String a ser verificada
     * @param tamanhoMaximo Tamanho máximo permitido
     * @return true se o tamanho for válido
     */
    public static boolean tamanhoMaximo(String texto, int tamanhoMaximo) {
        if (isNuloOuVazio(texto)) return true;
        return texto.trim().length() <= tamanhoMaximo;
    }
}