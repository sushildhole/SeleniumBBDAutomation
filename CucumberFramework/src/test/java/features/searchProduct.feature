
Feature: Search and Place the order for Products



Scenario: Search Experience for product search in both home and Offers page

Given User is on GreenCart landing Page
When user searched with Shortname "Tom" and extracted actual name of product
Then user searched for "Tom" Shortname in offers page to check if product exists
And validate prodcut name in offers page matches with landing page

