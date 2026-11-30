@import java.util.List
@import edu.cwi.UserAccount
@import edu.cwi.data.*


<%-- Parameters --%>
@param String title
@param Account account
@param List<Transaction> transactions


@template.jte.accountLayout(
    title = title,
    account = @`@template.jte.userAccount(name = Integer.toString(account.getId()), balance = account.toMoneyFormat())`,
    detail = @`@template.jte.transactionsList(transactions = transactions)
`
)