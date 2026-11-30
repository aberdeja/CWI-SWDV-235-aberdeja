package edu.cwi;

import io.javalin.http.Context;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import edu.cwi.data.User;

public class AuthController {

    record Pair(String a, String b) {
    }
     

    public static void authenticate(Context ctx) {

        UsersController usersController = new UsersController();

        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        User user = usersController.authenticateUser(ctx, username, password);

        if (user != null) {
            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());
            ctx.redirect("/accounts");
        } else {
            ctx.cookieStore().clear();
            ctx.redirect("/unauthorized.html");
        }
    }

    public static void logout(Context ctx) {
        ctx.cookieStore().clear();
        ctx.redirect("/");
    }

}
