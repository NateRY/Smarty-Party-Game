package Controller;

import database.PlayerDatabaseManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.io.IOException;

public class SP_Login_controller {

    private String username;
    private String password;
    private static Boolean logStatues = false;

    @FXML private TextField usernameField;
    @FXML private PasswordField pswField;
    @FXML private Button EnterButton;
    @FXML private Label loginFeedbackLabel;


    public void initialize() {
        //put link to database inside this method

        if (usernameField.getText().equals("") || pswField.getText().equals("")) {
            loginFeedbackLabel.setText("Please fill all the fields");
            loginFeedbackLabel.setTextFill(Color.RED);
            loginFeedbackLabel.setVisible(true);

            System.out.println("Current logStatues: " + logStatues);
            System.out.println("Fill all the fields");

        }

    }



    // Simple setter function for Username and password
    void setUsername() {
        username = usernameField.getText();
    }
    void setPassword() {
        password = pswField.getText();
    }


    // Simple getter function for Username and password
    String getUsername() {
        return username;
    }
    String getPassword() {
        return password;
    }



    boolean checkInputLength() {
        //Is a boolean to be used in login and account creation functions

        //checks the length of password string
        if (getPassword().length() < 8) {
            loginFeedbackLabel.setText("Password must be at least 8 characters long.");
            loginFeedbackLabel.setVisible(true);
            loginFeedbackLabel.setTextFill(Color.RED);
            pswField.setText("");
            setPassword();
            return false;
        }
        else if (getUsername().length() < 4){
            //checks the length of the username

            loginFeedbackLabel.setText(loginFeedbackLabel.getText() +  "\nUsername is too short!");
            usernameField.setText("");
            setUsername();
            pswField.setText("");
            setPassword();
            return false;
        }
        return true;
    }









   @FXML public void LoginCheck() {
        //if return 'logStatues' is true then
        // the visibility will turn to a success
       if (usernameField.getText().equals("") || pswField.getText().equals("")) {
           loginFeedbackLabel.setText("Please fill all the fields " +
                   "\nPassword must be at least 8 characters long.");
           loginFeedbackLabel.setVisible(true);
           loginFeedbackLabel.setTextFill(Color.RED);

           System.out.println("Fill all the fields");
           return;
       }


       //sets the username and password before sending it to
       //the database connector
       setUsername();
       setPassword();


       //Tries to find the user in Database
        logStatues = PlayerDatabaseManager.verifylogin(getUsername(), getPassword());

        //Meant for debugging
       System.out.println("Current logStatues: " + logStatues);


        if(!logStatues) {

            loginFeedbackLabel.setText("Login Failed! Wrong Username or Password");
            loginFeedbackLabel.setTextFill(Color.RED);
            loginFeedbackLabel.setVisible(true);

        }else{
            loginFeedbackLabel.setTextFill(Color.GREEN);
            loginFeedbackLabel.setText("Login Successfully");
            loginFeedbackLabel.setVisible(true);
            System.out.println("This is current User: " + getUsername());

            try{
                //empties password, so it is not stored in anywhere
                //but the database
                password = "";
                setUsername();

                goHome(); //returns user to Home scene

            } catch (IOException e) {
                e.printStackTrace();
            }


        }


    }


    @FXML public void CreateNewPlayer() {

        // Prevents empty login
        if (usernameField.getText().isEmpty() || pswField.getText().isEmpty()) {
            loginFeedbackLabel.setText("Please fill all the fields " +
                    "\nPassword must be at least 8 characters long.");
            loginFeedbackLabel.setVisible(true);
            loginFeedbackLabel.setTextFill(Color.RED);

            System.out.println("Fill all the fields");
            return;
        }


        setUsername();
        setPassword();

        //Checks length and existence of input
        if(!checkInputLength()) {return;}

        //Checks if login account already exist
        logStatues = PlayerDatabaseManager.verifylogin(getUsername(), getPassword());


        //If account exist then tell user to login
        if(logStatues){
            loginFeedbackLabel.setText("Profile already exists! Please login.");
            loginFeedbackLabel.setTextFill(Color.RED);
            loginFeedbackLabel.setVisible(true);
            logStatues = false;
            System.out.println("Current logStatues: " + logStatues);
            return;
        }





        // If false account exist, else new account was created
        logStatues = PlayerDatabaseManager.CreatePlayer(getUsername(),getPassword());


        if(!logStatues) {

            loginFeedbackLabel.setVisible(logStatues);
        }else
        {
            loginFeedbackLabel.setTextFill(Color.GREEN);
            loginFeedbackLabel.setText("Successfully Created Account");
            loginFeedbackLabel.setVisible(true);
            System.out.println("This is current User: " + getUsername());


        }

    }



    //This sends the user back to the home screen
    @FXML public void goHome() throws IOException {
        Scene_Controller.setRoot("SP_HomeScreen");
    }



}
