Feature: Change profile picture Module API automation

  Scenario: Verify profile picture has changed in application through api
    Given User add headers and bearer authorization for accessing change profile pic endpoint
    When User should add multipart to change the "profile_picture"
    And User send "POST" request for change profilepic endpoint
    And User verify the status code is 200
    Then User verify the change profilepic response message matches as "Profile updated Successfully"
