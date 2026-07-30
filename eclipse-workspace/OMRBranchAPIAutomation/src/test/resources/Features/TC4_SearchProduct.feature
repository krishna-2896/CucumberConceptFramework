Feature: Search product Module API automation

  Scenario Outline: Verify search the product in application through api
    Given User add headers to search the product
    When User add request body for search product "<Product>"
    And User send "POST" request for search product endpoint
    And User verify the status code is 200
    Then User verify the search product response message matches "OK"

    Examples: 
      | Product |
      | Nuts    |
