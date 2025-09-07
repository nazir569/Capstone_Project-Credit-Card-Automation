Feature: Positive Flows in NopCommerce

  Scenario: Successful login with valid credentials
    Given I open the NopCommerce homepage
    When I login with valid email "valid_email@test.com" and password "ValidPassword123"
    Then I should see the link "My account"

  Scenario: Successful registration with unique email
    Given I open the NopCommerce homepage
    When I register with unique valid details
    Then I should see success message "Your registration completed"
