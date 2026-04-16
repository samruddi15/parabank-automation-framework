package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class AccountApi {
	
	String baseUrl = "https://parabank.parasoft.com/parabank";
	
	public double getAccountBalance(String accountId)
	{
		Response res = RestAssured.given()
				.baseUri(baseUrl)
				.when().get("/services/bank/accounts/" + accountId);

		System.out.println("Status code: " + res.getStatusCode());
		System.out.println("Response body: " + res.getBody().asString());

		String contentType = res.getContentType();
		if (contentType != null && contentType.contains("application/json")) {
			try {
				return res.jsonPath().getDouble("account.balance");
			} catch (Exception e) {
				throw new RuntimeException("Failed to parse JSON response: " + res.getBody().asString(), e);
			}
		} else if (contentType != null && contentType.contains("application/xml")) {
			try {
				String balanceStr = res.xmlPath().getString("account.balance");
				return Double.parseDouble(balanceStr);
			} catch (Exception e) {
				throw new RuntimeException("Failed to parse XML response: " + res.getBody().asString(), e);
			}
		} else {
			throw new RuntimeException("Response is not JSON or XML. Content-Type: " + contentType + ". Body: " + res.getBody().asString());
		}
	}

}