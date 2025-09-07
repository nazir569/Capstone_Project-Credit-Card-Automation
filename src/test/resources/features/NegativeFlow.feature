Feature: Negative Flows in NopCommerce

  Scenario: Unsuccessful login with wrong password
    Given I open the NopCommerce homepage
    When I login with invalid email "valid_email@test.com" and wrong password "WrongPass"
    Then I should see error message "Login was unsuccessful"

  Scenario: Registration fails with already existing email
    Given I open the NopCommerce homepage
    When I register with already existing email "valid_email@test.com"
   Then I should see error message "The specified email already exists"
