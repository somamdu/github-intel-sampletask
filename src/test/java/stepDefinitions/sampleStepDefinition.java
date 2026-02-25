package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import pages.DashboardPage;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Set;

import static pages.LoginPage.*;
import static pages.DashboardPage.*;

public class sampleStepDefinition {

    @Given("User launches techlistic")
    public void user_launches_techlistic() throws InterruptedException {
        launch_Application();
    }
    @Then("user navigates to home page and enter credentials")
    public void user_navigates_to_home_page_and_enter_credentials() {
        enter_Usercredentials();
        enter_personaldetails();
    }

    @Then("validate the title of the homepage")
    public void validate_the_title_of_the_homepage() {
            validate_title();
    }

}