package HospitalManagementSystem;
import java.sql.Connection;
import java.util.Scanner;

public class Paitent{
    private_Connection connection;
    private Scanner scanner;
     public Patient(Connection connection , Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
     }
     public void addPatient(){
        System.out.print("Enter Patient NAME:");
        String name = scanner.next();
        System.out.print("Enter Patient Age:");
        int age = scanner.nextInt();
        System.out.print("Enter Patient Gender:");
        String gender = scanner.next(); 

        try{
            String query = "Insert Into patients(name,age,gender) Values(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(parameterindex:1,Name);
            preparedStatement.setInt(prameterindex:2,Age);
            preparedStatement.setString(parameterindex:3,Gender);
            int affectedRows = preparedStatement.executeUpdate();
            id(affectedRows>0){
                System.out.println("Patient Added Succesfully!!");
            }else{
                System.out.println("Failed to add Patient!!");

            }

        }catch(SQLException e){
            e.printStackTrace();
        }
     }
     public void viewPatients(){
        String query = "select + from patients";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultset = prepareStatement.executeQuery();
            System.out.println("Patients:");
            System.out.println("+------------------+-----------------------------+------------------------------+-----------------------------+");
            System.out.println("| Patient ID       |  Name                       | Age                          |Gender                       |");
            System.out.println("+------------------+-----------------------------+------------------------------+-----------------------------+");
            while(resultSet.next()){
                int id = resultSet.getInt(columnLabel:"id");
                String name = resultSet.getString(columnLable:"name");
                int age = resultSet.getInt(columnLabel:"age");
                String gender = resultset.getString(columnLabel:"gender");
                System.out.printf("|%-18s|%-29s|%-30s|%-29s|\n",id,name,age,gender);
                System.out.println("+------------------+-----------------------------+------------------------------+-----------------------------+");
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
     }   
     public boolean getPatientById(int id){
        String query = "SELECT * FROM patients WHERE id = ?";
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