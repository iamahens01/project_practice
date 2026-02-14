@outline
Feature: Validating Price by Filter Feature

   Scenario Outline: Validating Price by Filter is working correctly
     Given User is on search screen
     When  dropdown filter by price is clicked 
     And Range <range> is selected
     Then price is validated
     
     
     
     Examples:
      | range     |          
      |"Below ₹60"| 
      |"₹60 - ₹70"| 
      |"Above ₹70"| 

