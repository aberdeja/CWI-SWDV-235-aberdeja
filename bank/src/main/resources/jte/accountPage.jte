@import java.util.List
@import edu.cwi.data.*


<%-- Parameters --%>
@param String title
@param Account account
@param List<Transaction> transactions


@template.jte.accountLayout(
    title = title,
    account = @`@template.jte.userAccount(
        name = Integer.toString(account.getId()),
        balance = account.toMoneyFormat()
    )`,
    detail = @`
        @template.jte.transactionsList(transactions = transactions)

        <form action="/account/${account.getId()}/transactions"
              method="post"
              class="mt-3">
            <div>
                <label for="description">Description</label>
                <input id="description"
                       name="description"
                       type="text"
                       required>
            </div>

            <div>
                <label for="amount">Amount</label>
                <input id="amount"
                       name="amount"
                       type="number"
                       step="0.01"
                       min="0.01"
                       required>
            </div>

            <div>
                <label for="transactionType">Type</label>
                <select id="transactionType" name="transactionType" required>
                    <option value="DEPOSIT">Deposit</option>
                    <option value="WITHDRAWAL">Withdrawal</option>
                </select>
            </div>

            <button type="submit">Add Transaction</button>
        </form>
    `
)