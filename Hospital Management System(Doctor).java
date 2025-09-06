package HospitalManagementSystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor{
    private_Connection connection;
    
     public Doctor(Connection connection ){
        this.connection = connection;
        }
     
     public void viewDoctor(){
        String query = "select + from doctors";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultset = prepareStatement.executeQuery();
            System.out.println("Doctors:");
            System.out.println("+------------------+-----------------------------+------------------------------+");
            System.out.println("| Doctor ID        |  Name                       | Specialization               |");
            System.out.println("+------------------+-----------------------------+------------------------------+");
            while(resultSet.next()){
                int id = resultSet.getInt(columnLabel:"id");
                String name = resultSet.getString(columnLable:"name");
                String specialization = resultset.getString(columnLabel:"specialization");
                System.out.printf("|%-18s|%-29s|%-30s|\n"id,name,specialization);
                System.out.println("+------------------+-----------------------------+------------------------------+");
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
     }   
     public boolean getDoctorById(int id){
        String query = "SELECT * FROM doctors WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(parameterindex:1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
     }

     
}