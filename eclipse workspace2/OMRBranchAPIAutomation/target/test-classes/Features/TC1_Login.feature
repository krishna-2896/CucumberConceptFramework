Feature: Login Module API Automation

  Scenario: Get user logtoken from login endpoint
    Given User add header
    When User add basic authentication for login
    And User send "POST" request for login endpoint
    And User verify the status code is 200
    Then User verify the login response body firstname present as "krishna" and get the logtoken saved
