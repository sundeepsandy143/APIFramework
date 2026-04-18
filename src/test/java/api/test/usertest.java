package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.Userendpoints;
import api.payload.user;
import io.restassured.response.Response;


public class usertest {
	
	Faker faker;
user userpayload;
	
	public Logger logger;
	
	@BeforeClass
	public void setupData() {
		
				
		faker = new Faker();
		userpayload = new user();
		
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5, 10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());	
		
		//logs
		logger = LogManager.getLogger(this.getClass());
		
		
	}
		
	@Test(priority=1)
	public void Testpostuser() {
		
		logger.info("**********Creating user*********");
	
		Response response = Userendpoints.createuser(userpayload);
	response.then().log().all();
	
	Assert.assertEquals(response.getStatusCode(), 200);
	logger.info("**********user is created*********");
	
	}
	
	@Test(priority=2)
	public void TestGetuser() {
		logger.info("**********reading user*********");
		
	Response response=	Userendpoints.readuser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("**********readed the user*********");
	}
	
	@Test(priority=3)
	public void testupdateuser()
	{
		logger.info("**********updating the user*********");
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		
	Response response=	Userendpoints.updateuser(this.userpayload.getUsername(), userpayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("**********updated the user*********");
		
		//after update
		Response responseAfterupdate=	Userendpoints.readuser(this.userpayload.getUsername());
		responseAfterupdate.then().log().body();
		
		Assert.assertEquals(responseAfterupdate.getStatusCode(), 200);
		
			
	}	
	
	@Test(priority=4)
	public void testdeleteuser() {
		logger.info("**********user is deleting *********");
	Response response=	Userendpoints.deleteuser(this.userpayload.getUsername());
	Assert.assertEquals(response.getStatusCode(), 200);
	
	logger.info("**********user is deleted*********");
	}

	
	
}
