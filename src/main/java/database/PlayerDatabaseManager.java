package database;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

public class PlayerDatabaseManager {
    //Database Access Object
    static Connection conn = DatabaseManager.connect();




    public static boolean verifylogin(String username, String password) {

        // Checks if ether username or password is empty
        if(username.isEmpty() || password.isEmpty()) {return  false;}



        String loginStatement = "SELECT * FROM player WHERE username = ? AND password = ?";
        // Idea for password hashing
        //String loginStatement = "SELECT id, password_hash FROM player WHERE username = ?";


        try{


            PreparedStatement statement = conn.prepareStatement(loginStatement);

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            return resultSet.next();

        } catch (Exception e){

            e.printStackTrace();
        }

        return false;

    }



    public static boolean CreatePlayer(String username, String password) {

        if(verifylogin(username, password)){return false;}



        String loginStatement = "INSERT INTO player (username, password) VALUES (?, ?)";


        try{

            PreparedStatement statement = conn.prepareStatement(loginStatement);

            statement.setString(1, username);
            statement.setString(2, password);

            int row =  statement.executeUpdate();

            if(row > 0){
                System.out.println("Successfully Created Player");
                return true;
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        return false;
    }




    public static String getUserAccount(String username, String password) {



        String getUsernameStatment = "SELECT * FROM player WHERE username = ? AND password = ?";

        try{
            PreparedStatement statement = conn.prepareStatement(getUsernameStatment);
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                return resultSet.getString("username");
            }



        }catch (Exception e){
            e.printStackTrace();
        }

        return  null;
    }




    public static boolean UpdatePlayer(String username, int id) {
        //This function will update Player account at the end of each round

        return false;
    }


    public static boolean DeletePlayer(String username, int id) {
        //This will be used to delete players form the database


        return false;
    }



    public static boolean clearDatabaseTable() {
        // Clears the ENTIRE TABLE. Use only for Software development!

        String sql = "TRUNCATE TABLE player";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int rowsDeleted = ps.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }








}
