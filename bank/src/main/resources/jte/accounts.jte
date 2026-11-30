@import edu.cwi.data.*
@import java.util.List

@param List<Account> accounts

<div class="border rounded-3 overflow-auto">
    <table class="table table-striped">
        <thead>
            <tr>
                <th scope="col">Account</th>
                <th scope="col">Balance</th>
                <th></th>
            </tr>
        </thead>
        <tbody>
        @for(var account : accounts)
            <tr>
                <th scope="row">${account.getId()}</th>
                <td>${account.toMoneyFormat()}</td>
                <td>
                    <a href="/account/${account.getId()}">Detail</a>
                </td>
            </tr>
            @endfor
        </tbody>
    </table>
</div>