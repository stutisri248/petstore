package api.test;

import com.github.javafaker.Faker;

import api.endpoints.userendpoints;
import api.payload.user;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.List;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import io.restassured.matcher.RestAssuredMatchers;



public class userTests {
	Faker faker;
	user payload;
	public Logger logger;
	@BeforeClass
	public void setUpData() {
		faker = new Faker();
		logger = Logger.getLogger(this.getClass());
		payload = new user();
		payload.setId(faker.idNumber().hashCode());
		payload.setFirstName(faker.name().firstName());
		payload.setLastName(faker.name().lastName());
		payload.setEmail(faker.internet().emailAddress());
		payload.setPassword(faker.internet().password());
		payload.setPhone(faker.phoneNumber().cellPhone());
		payload.setUsername(faker.name().username());
		
	}
	
	@Test(priority =1)
	public void testPostUser() {
		logger.info("start");
		Response res = userendpoints.createUser(payload);
		res.then().log().all();
		Assert.assertEquals(res.statusCode(), 200);
		logger.info("end");
	}
	
	@Test(priority =2)
	public void testgetUser() {
		Response res = userendpoints.readUser(this.payload.getUsername());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(priority =3)
	public void testUpdateUser() {
		payload.setFirstName(faker.name().firstName());
		payload.setLastName(faker.name().lastName());
		payload.setEmail(faker.internet().emailAddress());
		Response res = userendpoints.updateUser(this.payload.getUsername(),payload);
		res.then().log().all();
		Assert.assertEquals(res.statusCode(), 200);
		Response responseAfterUpdate = userendpoints.readUser(this.payload.getUsername());
		Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
	}
	
	@Test(priority =4)
	public void testdeleteUser() {
		Response res = userendpoints.deleteUser(this.payload.getUsername());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	
}
