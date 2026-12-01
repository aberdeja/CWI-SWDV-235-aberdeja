package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.data.*;
@SuppressWarnings("unchecked")
public final class JteaccountPageGenerated {
	public static final String JTE_NAME = "jte/accountPage.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,5,5,5,5,10,10,14,14,17,17,17,17,18,18,20,20,20,20,51,51,51,51,51,5,6,7,7,7,7};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String title, Account account, List<Transaction> transactions) {
		jteOutput.writeContent("\r\n\r\n");
		gg.jte.generated.ondemand.jte.JteaccountLayoutGenerated.render(jteOutput, jteHtmlInterceptor, title, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				gg.jte.generated.ondemand.jte.JteuserAccountGenerated.render(jteOutput, jteHtmlInterceptor, Integer.toString(account.getId()), account.toMoneyFormat());
			}
		}, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				jteOutput.writeContent("\r\n        ");
				gg.jte.generated.ondemand.jte.JtetransactionsListGenerated.render(jteOutput, jteHtmlInterceptor, transactions);
				jteOutput.writeContent("\r\n\r\n        <form action=\"/account/");
				jteOutput.setContext("form", "action");
				jteOutput.writeUserContent(account.getId());
				jteOutput.setContext("form", null);
				jteOutput.writeContent("/transactions\"\r\n              method=\"post\"\r\n              class=\"mt-3\">\r\n            <div>\r\n                <label for=\"description\">Description</label>\r\n                <input id=\"description\"\r\n                       name=\"description\"\r\n                       type=\"text\"\r\n                       required>\r\n            </div>\r\n\r\n            <div>\r\n                <label for=\"amount\">Amount</label>\r\n                <input id=\"amount\"\r\n                       name=\"amount\"\r\n                       type=\"number\"\r\n                       step=\"0.01\"\r\n                       min=\"0.01\"\r\n                       required>\r\n            </div>\r\n\r\n            <div>\r\n                <label for=\"transactionType\">Type</label>\r\n                <select id=\"transactionType\" name=\"transactionType\" required>\r\n                    <option value=\"DEPOSIT\">Deposit</option>\r\n                    <option value=\"WITHDRAWAL\">Withdrawal</option>\r\n                </select>\r\n            </div>\r\n\r\n            <button type=\"submit\">Add Transaction</button>\r\n        </form>\r\n    ");
			}
		});
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String title = (String)params.get("title");
		Account account = (Account)params.get("account");
		List<Transaction> transactions = (List<Transaction>)params.get("transactions");
		render(jteOutput, jteHtmlInterceptor, title, account, transactions);
	}
}
