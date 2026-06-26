package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class APICucDemo1 {

	ValidatableResponse validatableReponse;
	@Given("I send request to get user details")
	public void i_send_request_to_get_user_details() {
		validatableReponse = 
		given()
	   	.header("x-api-key","reqres_55aa2f4b33ce4b28ae0d8132143dbce2")
		.contentType(ContentType.JSON)
	.when()
		.get("https://reqres.in/api/users/2").then();
	}

	@Then("the response will return with status {int} and first_name Janet")
	public void the_response_will_return_with_status_and_first_name_janet(Integer int1) {
		validatableReponse.assertThat()
			.statusCode(200)
			.body("data.first_name",equalTo("Janet"))
			 .log().all();
	}
	
}
