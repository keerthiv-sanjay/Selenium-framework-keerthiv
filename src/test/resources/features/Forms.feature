@Smoke
Feature: Forms

Background:
    Given User launches the browser
    When Navigate to Forms Page


Scenario Outline: Enter First Name

And User enters first name "<FirstName>"
And User enters last name "<LastName>"
And User enters email "<Email>"
And User selects gender as Male
And User enters mobile number "<Phone>"
And User enters current address "<Address>"
And User clicks Submit
Then Submission should be successful

Examples:
| FirstName | LastName | Email              |Phone      |Address   |
| Keerthiv  | Sanjay   | keerthiv@test.com  |8888888888 |Coimbatore|
| Cristiano | Ronaldo  | Ron@test.com       |8888877778 |Portugal|