@Smoke
Feature: Alert, Frame & Windows

Background:
    Given User launches the browser
    When Navigate to AlertFrameWindows Page
    
Scenario: Verify opening a new browser tab
    And User opens the Browser Windows Page
    And User clicks the new tab
    Then User returns to the parent tab "demosite"
    

Scenario: Verify opening a new browser window
    And User opens the Browser Windows Page
    Then User clicks the new window and verifies return to parent window "demosite"
    

Scenario: Verify opening a new window message
    And User opens the Browser Windows Page
    Then User clicks the new window message and verifies return to parent window "demosite"
    
@Regression @smoke
Scenario: Verify all alert types
    And User opens the Alert Windows Page
    And User clicks the see alert type
    And User clicks the confirm box type
    Then User clicks the prompt box type "Kv Sanjay"
    

Scenario: Verify nested frames
    And User opens the Nested Frames Page
    And User navigates to parent frame "Parent frame"
    And User navigates to child frame "Child Iframe"
    Then verifies whether the frames are working properly "demosite"
    

Scenario: Verify modal dialog boxes
    And User opens the Modal Dialog box Page
    And User clicks the small dialog box
    Then verifies whether the small dialog box is working properly
    And User clicks the Large dialog box
    Then verifies whether the Large dialog box is working properly