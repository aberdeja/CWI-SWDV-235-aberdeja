package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.data.*;
@SuppressWarnings("unchecked")
public final class JtetransactionsListGenerated {
	public static final String JTE_NAME = "jte/transactionsList.jte";
	public static final int[] JTE_LINE_INFO = {1,1,2,5,5,5,5,9,9,11,11,13,13,13,14,14,14,16,16,18,18,18,5,5,5,5};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, List<Transaction> transactions) {
		jteOutput.writeContent("\r\n<h1>Transactions</h1>\r\n<ul>\r\n\t");
		jteOutput.writeContent("\r\n\t<tbody>\r\n        ");
		for (var transaction : transactions) {
			jteOutput.writeContent("\r\n            <tr>\r\n                <th scope=\"row\">");
			jteOutput.setContext("th", null);
			jteOutput.writeUserContent(transaction.getId());
			jteOutput.writeContent("</th>\r\n                <td>");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(transaction.toMoneyFormat());
			jteOutput.writeContent("</td>\r\n            </tr>\r\n            ");
		}
		jteOutput.writeContent("\r\n        </tbody>\r\n</ul>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		List<Transaction> transactions = (List<Transaction>)params.get("transactions");
		render(jteOutput, jteHtmlInterceptor, transactions);
	}
}
