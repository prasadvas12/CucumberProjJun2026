Feature: Validation of ReqRes Get Method

  Scenario:
    Given I send request to get user details
    Then the response will return with status 200 and first_name Janet
