package com.gorest.crud.automation.cucumber.steps;

import com.gorest.crud.automation.userinfo.UserInfoSteps;
import com.gorest.crud.automation.utils.TestUtils;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;

import static org.hamcrest.Matchers.equalTo;

public class UserSteps {

    @Steps
    UserInfoSteps steps;

    static String name = null;
    static String email = null;
    static String gender = "Male";
    static String status = "active";
    static int userID;
    static String userName=null;
    @Given("GoRest User application is running")
    public void gorestUserApplicationIsRunning() {
       
    }

    @When("I create a new user by providing the information name {string} email {string} gender {string} status {string}")
    public void iCreateANewUserByProvidingTheInformationNameEmailGenderStatus(String _name, String _email, String gender, String status) {
        name =TestUtils.getRandomValue() + _name;
        email =TestUtils.getRandomValue() + _email;
        ValidatableResponse response = steps.createUser(name, email, gender, status);
        response.log().all().statusCode(201);
        userID = response.extract().path("id");
        userName=response.extract().path("name");

    }

    @Then("I verify that the user with name {string} is created")
    public void iVerifyThatTheUserWithNameIsCreated(String arg0) {
        ValidatableResponse response = steps.getUserInfoByID(userID);
        response.log().all().statusCode(200);
        response.body("name", equalTo(name));
       
    }

    @And("I update the user with information name {string} email {string} gender {string} status {string} and verify the updated user name")
    public void iUpdateTheUserWithInformationNameEmailGenderStatusAndVerifyTheUpdatedUserName(String _name, String email, String gender, String status) {
        name = "Update" + _name;
        ValidatableResponse response = steps.updateUser(name, email, gender, status, userID);
        response.log().all().statusCode(200);
        response.body("name", equalTo(name));
    }

    @Then("I delete the user that created with name {string} and verify user delete successfully")
    public void iDeleteTheUserThatCreatedWithNameAndVerifyUserDeleteSuccessfully(String arg0) {
        steps.deleteUserInfoByID(userID).statusCode(204);
        steps.getUserInfoByID(userID).statusCode(404);
    }
}
