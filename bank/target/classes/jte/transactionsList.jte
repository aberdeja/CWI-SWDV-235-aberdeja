<%-- Java imports --%>
@import java.util.List
@import edu.cwi.data.*

<%-- Parameters --%>
@param List<Transaction> transactions

<h1>Transactions</h1>
<ul>
	<%-- Loop through the transactions map --%>
	<tbody>
        @for(var transaction : transactions)
            <tr>
                <th scope="row">${transaction.getId()}</th>
                <td>${transaction.toMoneyFormat()}</td>
            </tr>
            @endfor
        </tbody>
</ul>