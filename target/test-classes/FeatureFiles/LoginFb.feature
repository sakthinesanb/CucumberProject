@sanity
Feature: To validate login functionality in facebook

 Scenario Outline: To validate login using valid email and invalid password
Given User have to open facbook url
And User have to maximize the window
When User have to enter "<EmailId>" and "<Password>"
And User have to click the login button
Then User have to be in the incorrect password page
And User have to close the browser
Examples:
					|EmailId            |Password|
					|qwerty             |78964666|
					|845256             |asdfg@|
					|testing@gmail.com  |testing@123|
					|asdfgh             |sdfgh|
					|selenium@yahoo.com |selenium@123|