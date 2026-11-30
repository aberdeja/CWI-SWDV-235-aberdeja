@import gg.jte.Content
@import edu.cwi.data.*
@import java.util.List

@param String title
@param edu.cwi.data.User user
@param List<Account> accounts

@template.jte.accountsLayout(
    title = title,
    header = @`@template.jte.header()`,
    content = @`
                @template.jte.user(user = user)
                @template.jte.accounts(accounts = accounts)
            `
)