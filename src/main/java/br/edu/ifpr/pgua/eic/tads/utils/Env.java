package br.edu.ifpr.pgua.eic.tads.utils;

import io.github.cdimascio.dotenv.Dotenv;

public class Env {

    private static Dotenv dotenv;

    static {
        try {
            dotenv = Dotenv.load();
        } catch (Exception e) {
            System.err.println("Arquivo .env não encontrado. Usando variáveis de ambiente do sistema.");
        }
    }

    public static String get(String key) {
        if (dotenv != null) {
            String value = dotenv.get(key);
            if (value != null) {
                return value;
            }
        }
        return System.getenv(key);
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }
}
