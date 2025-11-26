Selenium Java Maven Project
This project contains automated UI tests using Java, Selenium WebDriver, JUnit, and Maven.
It includes two example tests:
DuckDuckGo search test
YouTube search test
WebDriverManager is used, so no manual ChromeDriver setup is required.
Requirements
Before running the project, make sure you have:
Java 11 or newer
Maven installed
Google Chrome installed
How to Run the Project
Run all tests:
mvn test
Maven will automatically download all dependencies and set up ChromeDriver.
Project Structure
BaseTest.java -> WebDriver setup and teardown
DuckDuckGoTest.java -> Performs a search and checks page header
YoutubeTest.java -> Searches on YouTube and validates header
Included Tools
Java
Maven 
Selenium WebDriver
JUnit 5
WebDriverManager