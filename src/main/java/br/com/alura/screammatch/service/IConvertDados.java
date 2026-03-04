package br.com.alura.screammatch.service;

public interface IConvertDados {
    <T> T obterDados(String json, Class<T> classe);
}
