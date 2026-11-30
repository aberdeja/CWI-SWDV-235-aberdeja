package edu.cwi;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import org.mindrot.jbcrypt.BCrypt;

import edu.cwi.data.*;

import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;

public class UsersController implements CrudHandler {

    @Override
    public void getAll(Context ctx) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            ctx.json(mapper.getAllUsers());
        }
    }

    void getUserAccounts(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            AccountMapper accountMapper = session.getMapper(AccountMapper.class);
            List<Account> accounts = accountMapper.getUserAccounts(Integer.parseInt(resourceId));
            ctx.json(accounts);
        }
    }

    void getAccountTransactions(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            TransactionMapper transactionMapper = session.getMapper(TransactionMapper.class);
            List<Transaction> transactions = transactionMapper.getTransactionsByUserId(Integer.parseInt(resourceId));
            ctx.json(transactions);
        }
    }

    @Override
    public void getOne(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.getById(Integer.parseInt(resourceId));
            ctx.json(mapper.getById(Integer.parseInt(resourceId)));
        }
    }

    @Override
    public void update(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            User user = ctx.bodyAsClass(User.class);
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.update(user);
            session.commit();
            ctx.json(user);
        }
    }

    @Override
    public void delete(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.delete(Integer.parseInt(resourceId));
            session.commit();
            ctx.json(Map.of("id", resourceId, "deleted", true));
        }
    }

    public User authenticateUser(Context ctx, String username, String password) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.getByUserName(username);

            if (user != null) {
                if (BCrypt.checkpw(password, user.getPassword())) {
                    return user;
                }
            }

            return null;
        }
    }

    public User getUser(int userId) { 
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper userMap = session.getMapper(UserMapper.class);
            AccountMapper accountMap = session.getMapper(AccountMapper.class);
            User user = userMap.getById(userId);
            List<Account> accounts = accountMap.getUserAccounts(userId);
            user.setAccounts(accounts);

            return user;
        }
        
    }

    @Override
    public void create(Context ctx) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);
            AccountMapper accountMapper = session.getMapper(AccountMapper.class);
            TransactionMapper transactionMapper = session.getMapper(TransactionMapper.class);

            // deserialize the body json
            User user = ctx.bodyAsClass(User.class);

            Double deposit = Double.valueOf(5.00);

            // hash the user password
            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
            user.setPassword(hashedPassword);

            // insert the user
            userMapper.insert(user);

            // insert an account for the new user
            Account account = new Account();

            account.setUserId(user.getId());
            account.setBalance(deposit);

            accountMapper.insert(account);

            // insert the opening transaction
            Transaction transaction = new Transaction();

            transaction.setAccountId(account.getId());
            transaction.setTransactionType(TransactionType.DEPOSIT);
            transaction.setAmount(deposit);
            transaction.setDescription("Opening deposit.");

            transactionMapper.insert(transaction);

            // commit the session
            session.commit();

            // return the new user data
            ctx.json(user);
        }
    }
}