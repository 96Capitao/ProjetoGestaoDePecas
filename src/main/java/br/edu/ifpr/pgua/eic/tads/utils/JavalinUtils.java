package br.edu.ifpr.pgua.eic.tads.utils;

import io.javalin.Javalin;

public class JavalinUtils {

    public static Javalin makeApp(int port) {
        Javalin app = Javalin.create(config -> {
            config.http.generateEtags = true;
        });

        app.before(ctx -> {
            ctx.header("X-APP-VERSION", "1.0");
        });

        app.error(404, ctx -> ctx.json(new ErrorResponse(404, "Rota não encontrada")));
        app.error(500, ctx -> ctx.json(new ErrorResponse(500, "Erro interno do servidor")));

        app.start(port);
        return app;
    }

    static class ErrorResponse {
        public int status;
        public String message;

        ErrorResponse(int status, String message) {
            this.status = status;
            this.message = message;
        }
    }
}
