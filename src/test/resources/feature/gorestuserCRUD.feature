Feature: GoRest User Application

  As a user i want to test gorest user Application
  @sanity
  Scenario Outline: Verify CRUD operation of gorest user app
    Given GoRest User application is running
    When I create a new user by providing the information name "<name>" email "<email>" gender "<gender>" status "<status>"
    Then  I verify that the user with name "<name>" is created
    And I update the user with information name "<name>" email "<email>" gender "<gender>" status "<status>" and verify the updated user name
    Then I delete the user that created with name "<name>" and verify user delete successfully
    Examples:
      | name      | email              | gender | status   |
      | testuser  | testuser@test.com  | male   | active   |
      | testuser1 | testuser2@test.com | female | inactive |
