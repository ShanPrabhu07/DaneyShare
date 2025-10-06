Feature: Login page

Scenario Outline: Login using Paratext credentials

Given User is on the login page
Then User clicks on the login button
And User clicks login with paratext button on the Autho page
Then User enters "<userName>" on the registry page
And User performs login on the email page
Then User lands on the My projects Page

Examples:

|userName|
|jaswanth.k@ecgroup-intl.com|