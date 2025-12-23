package com.gorest.crud.automation.testsuite;

import com.gorest.crud.automation.testbase.TestBase;
import com.gorest.crud.automation.userinfo.UserInfoSteps;
import com.gorest.crud.automation.utils.TestUtils;
import com.jhlabs.math.VLNoise;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.Matchers.equalTo;

@RunWith(SerenityRunner.class)
public class UserInfoCrud extends TestBase {

    @Steps
    UserInfoSteps steps;
    static String name = TestUtils.getRandomValue() + "testuser";
    static String email = TestUtils.getRandomValue() + "test@test.com";
    static String gender = "Male";
    static String status = "active";
    static int userID;

    @Test
    public void test001() {
        ValidatableResponse response = steps.createUser(name, email, gender, status);
        response.log().all().statusCode(201);
        userID = response.extract().path("id");
    }

    @Test
    public void test002() {
        ValidatableResponse response = steps.getUserInfoByID(userID);
        response.log().all().statusCode(200);
        response.body("id", equalTo(userID));
    }

    @Test
    public void test003() {
        name = "Update" + name;
        ValidatableResponse response = steps.updateUser(name, email, gender, status, userID);
        response.log().all().statusCode(200);
        response.body("name", equalTo(name));
    }

    @Test
    public void test004() {
        steps.deleteUserInfoByID(userID).statusCode(204);
        steps.getUserInfoByID(userID).statusCode(404);
    }


}
