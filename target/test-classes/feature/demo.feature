Feature:Login functionality
Scenario:
testing with valid username and password
Given Open the browser
When click on login in homepage
And Enter valid name
And Enter valid password
And click on login
Then welcome page should appear
And close the browser