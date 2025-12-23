package com.gorest.crud.automation.userinfo;

import com.gorest.crud.automation.constants.EndPoints;
import com.gorest.crud.automation.model.UserPojo;
import io.cucumber.java.af.En;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

public class UserInfoSteps {

    @Step
    public ValidatableResponse createUser(String name, String email, String gender, String status) {
        UserPojo userPojo = new UserPojo();
        userPojo.setName(name);
        userPojo.setEmail(email);
        userPojo.setGender(gender);
        userPojo.setStatus(status);

        return SerenityRest.given()
                .header("Authorization", "Bearer " + EndPoints.AUTHTOKEN)
                .header("Content-Type", "application/json")
                .when()
                .body(userPojo)
                .post()
                .then();

    }

    @Step
    public ValidatableResponse getUserInfoByID(int userID) {
        return SerenityRest.given()
                .header("Authorization", "Bearer " + EndPoints.AUTHTOKEN)
                .pathParam("user_id", userID)
                .when()
                .get(EndPoints.GET_SINGLE_USER_BY_ID)
                .then();
    }

    @Step
    public ValidatableResponse updateUser(String name, String email, String gender, String status ,int userID) {
        UserPojo userPojo = new UserPojo();
        userPojo.setName(name);
        userPojo.setEmail(email);
        userPojo.setGender(gender);
        userPojo.setStatus(status);

       return SerenityRest.given()
                .header("Authorization", "Bearer " + EndPoints.AUTHTOKEN)
                .header("Content-Type", "application/json")
                .pathParam("user_id",userID)
                .when()
                .body(userPojo)
                .put(EndPoints.UPDATE_USER_BY_ID)
                .then();
    }

    @Step
    public ValidatableResponse deleteUserInfoByID(int userID) {
        return SerenityRest.given()
                .header("Authorization", "Bearer " + EndPoints.AUTHTOKEN)
                .pathParam("user_id", userID)
                .when()
                .delete(EndPoints.DELETE_USER_BY_ID)
                .then();
    }

}
