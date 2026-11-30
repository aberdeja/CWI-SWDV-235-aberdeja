package edu.cwi;

import edu.cwi.data.Account;
import edu.cwi.data.AccountMapper;
import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.Transaction;
import edu.cwi.data.TransactionMapper;
import edu.cwi.data.User;
import io.javalin.http.Context;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class AccountController {
    public static void renderAccount(Context ctx) {
        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/unauthorized");
            return;
        }

        User user = new UsersController().getUser(userId);

        if (user == null) {
            ctx.redirect("/unauthorized");
            return;
        }

        // to do: get the account from the account mapper
        // to do: get the account transactions from the transaction mapper
        // to do: pass the account and transactions to the jte template

        String accountIdParam = ctx.pathParam("id");

        try {
            int accountId = Integer.parseInt(accountIdParam);

            try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
        
                    AccountMapper accountMapper = session.getMapper(AccountMapper.class);
                    TransactionMapper transactionMapper =
                            session.getMapper(TransactionMapper.class);

                    Account account = accountMapper.getAccount(accountId);

                    if (account == null) {
                        ctx.redirect("/unauthorized");
                        return;
                    }

                    List<Transaction> transactions =
                            transactionMapper.getAccountTransactions(accountId);

                    ctx.render("jte/accountPage.jte", Map.of(
                            "title", "Account Details",
                            "account", account,
                            "transactions",
                            transactions != null ? transactions : List.of()));
                }
        } catch (NumberFormatException exception) {
            ctx.redirect("/unauthorized");
        } catch (Exception exception) {
            ctx.status(500).result("Unable to load account");
        }
    }



    public static void renderAccounts(Context ctx) {
        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/unauthorized");
            return;
        }

        User user = new UsersController().getUser(userId);

        if (user == null) {
            ctx.redirect("/unauthorized");
            return;
        }

        List<Account> accounts = user.getAccounts();

        ctx.render("jte/accountsPage.jte", Map.of(
                "title", "Accounts",
                "user", user,
                "accounts", accounts != null ? accounts : List.of()));

    }
}
