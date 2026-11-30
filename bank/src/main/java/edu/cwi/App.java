package edu.cwi;

import io.javalin.Javalin;

import static io.javalin.apibuilder.ApiBuilder.*;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import io.javalin.rendering.template.JavalinJte; // <-- import jte
import io.javalin.http.UnauthorizedResponse;
import io.javalin.http.staticfiles.Location;

public class App {
    public static void main(String[] args) {
        var app = Javalin.create(config -> {

            config.staticFiles.add("/public", Location.CLASSPATH);

            config.fileRenderer(new JavalinJte()); // <-- set jte as the renderer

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

            path("/account/{id}", List.of(AppRole.CUSTOMER), () ->
                get(AccountController::renderAccount));

            path("/users", List.of(AppRole.ADMIN), () ->
                crud("/{id}", new UsersController()));

            get("/unauthorized", ctx ->
                ctx.status(401).result("Unauthorized: Please log in."));
        });
    });

    app.start(7070);
}
}