Feature: Address Module API automation

  Scenario Outline: Verify add address to the application through api
    Given User add headers and bearer authorization for accessing address endpoints
    When User add request body for Add new address "<first_name>","<last_name>","<mobile>","<apartment>","<state>","<city>","<country>","<zipcode>","<address>" and "<address_type>"
    And User send "POST" request for addUserAddress endpoint
    And User verify the status code is 200
    Then User verify the addUserAddress response message matches "Address added successfully"

    Examples: 
      | first_name | last_name | mobile     | apartment | state | city | country | zipcode | address | address_type |
      | Krishna    | Kumar     | 9715260634 | kRS       |     6 |   24 |      13 |  641049 | Chennai | Home         |

  Scenario Outline: Verify update address to the application through API
    Given User add headers and bearer authorization for accessing address endpoints
    When User add request body for address "<first_name>","<last_name>","<mobile>","<apartment>","<state>","<city>","<country>","<zipcode>","<address>" and "<address_type>"
    And User sent "PUT" request for update existing address
    And User verify the status code is 200
    Then User verify the update existing address response message matches "Address updated successfully"

    Examples: 
      | first_name | last_name | mobile     | apartment | state | city | country | zipcode | address | address_type |
      | Krishna    | Kumar     | 9715260634 | kRS       |     6 |   24 |      13 |  641049 | Chennai | Home         |

  Scenario: Verify Get address to the application through API
    Given User add headers and bearer authorization for accessing address endpoints
    When User sent "GET" request for Get existing address
    And User verify the status code is 200
    Then User get response body for address and verify the Get existing address response message matches "OK"

  Scenario: Verify Delete address to the application through API
    Given User add headers and bearer authorization for accessing address endpoints
    When User add request body for delete address
    And User sent "DELETE" request for Delete existing address
    And User verify the status code is 200
    Then User verify the Delete existing address response message matches "Address deleted successfully"
