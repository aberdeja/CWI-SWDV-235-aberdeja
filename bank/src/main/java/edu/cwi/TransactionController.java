package edu.cwi;

import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.Transaction;
import edu.cwi.data.TransactionMapper;
import edu.cwi.data.TransactionType;
import io.javalin.http.Context;
import org.apache.ibatis.session.SqlSession;

public class TransactionController {
    public static void create(Context ctx) {
        try {
            int accountId = Integer.parseInt(ctx.pathParam("id"));

            String description = ctx.formParam("description");
            double amount = Double.parseDouble(ctx.formParam("amount"));

            TransactionType transactionType =
                    TransactionType.valueOf(ctx.formParam("transactionType"));

            if (description == null || description.isBlank()) {
                ctx.status(400).result("Description is required");
                return;
            }

            if (amount <= 0) {
                ctx.status(400).result("Amount must be greater than zero");
                return;
            }

            Transaction transaction = new Transaction();
            transaction.setAccountId(accountId);
            transaction.setDescription(description.trim());
            transaction.setAmount(amount);
            transaction.setTransactionType(transactionType);

            try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
                TransactionMapper mapper =
                        session.getMapper(TransactionMapper.class);

                mapper.insert(transaction);
                session.commit();
            }

            ctx.redirect("/account/" + accountId);
        } catch (NumberFormatException exception) {
            ctx.status(400).result("Invalid account or transaction amount");
        } catch (IllegalArgumentException exception) {
            ctx.status(400).result("Invalid transaction type");
        }
    }
}