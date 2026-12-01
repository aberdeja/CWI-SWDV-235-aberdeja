package edu.cwi;

import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.http.staticfiles.Location;
import io.javalin.rendering.template.JavalinJte;

import java.util.List;

import static io.javalin.apibuilder.ApiBuilder.crud;
import static io.javalin.apibuilder.ApiBuilder.get;
import static io.javalin.apibuilder.ApiBuilder.path;
import static io.javalin.apibuilder.ApiBuilder.post;

public class App {
    public static void main(String[] args) {
        var app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
            config.fileRenderer(new JavalinJte());

            config.routes.beforeMatched(ctx -> {
                if (ctx.routeRoles().isEmpty()) {
                    return;
                }

                String role = ctx.cookieStore().get("user-role");

                if (role == null) {
                    throw new UnauthorizedResponse();
                }

                AppRole appRole;
                try {
                    appRole = AppRole.valueOf(role);
                } catch (IllegalArgumentException exception) {
                    throw new UnauthorizedResponse();
                }

                if (!ctx.routeRoles().contains(appRole)) {
                    throw new UnauthorizedResponse();
                }
            });

            config.routes.apiBuilder(() -> {
                path("/login", () -> post(AuthController::authenticate));
                path("/logout", () -> get(AuthController::logout));

                path("/accounts", List.of(AppRole.CUSTOMER), () ->
                        get(AccountController::renderAccounts));

                path("/account/{id}", List.of(AppRole.CUSTOMER), () -> {
                    get(AccountController::renderAccount);
                    post("/transactions", TransactionController::create);
                });

                path("/users", List.of(AppRole.ADMIN), () ->
                        crud("/{id}", new UsersController()));

                get("/unauthorized", ctx ->
                        ctx.status(401).result("Unauthorized: Please log in."));
            });
        });

        app.start(7070);
    }
}