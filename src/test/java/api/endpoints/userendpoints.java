package api.endpoints;

import api.payload.user;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.List;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import io.restassured.matcher.RestAssuredMatchers;


public class userendpoints {
	
	public static Response createUser (user payload) {
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.when()
				.post(routes.post_user_URL);
		return response;
	}

	public static Response readUser (String username) {
		Response response = given()
				.pathParam("username", username)
				.when()
				.get(routes.get_user_URL);
		return response;
	}
	public static Response updateUser (String username, user payload) {
		Response response = given().
				contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.pathParam("username", username)
				.when()
				.put(routes.update_user_URL);
		return response;
	}
	public static Response deleteUser (String username) {
		Response response = given()
				.pathParam("username", username)
				.when()
				.delete(routes.get_user_URL);
		return response;
	}
}
