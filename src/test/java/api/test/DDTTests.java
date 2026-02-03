package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.userendpoints;
import api.payload.user;
import api.utilities.dataProvider;
import io.restassured.response.Response;

public class DDTTests {

	@Test(priority=1, dataProvider="data", dataProviderClass = dataProvider.class)
	public void testPostUser(String userID, String username, String firstName, String lastname, String email, String password, String phone) {
		user userPayload = new user();
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(username);
		userPayload.setFirstName(firstName);
		userPayload.setLastName(lastname);
		userPayload.setEmail(email);
		userPayload.setPassword(password);
		userPayload.setPhone(phone);
		Response res  = userendpoints.createUser(userPayload);
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	@Test(priority=1, dataProvider="username", dataProviderClass = dataProvider.class)
	public void testDeleteUser(String userID) {
		Response res  = userendpoints.deleteUser(userID);
		Assert.assertEquals(res.getStatusCode(),200 );
	}
	
}
