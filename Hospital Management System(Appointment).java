package HospitalManagementSystem;
import java.sql.DriverManager;
import java.util.Scanner;
public class HospitalManagementSystem{
    private static final String url = "HospitalManagementSystem";
    private static final String username = "root";
    private static final String password = "Admin@123";

  public static void main(String[] args) {
    try{
        Class.forName(className: "com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e){
        e.printStackTrace();
    }
    Scanner scanner = new Scanner(System.in);
    try{
        Connection connection = DriverManager.getConnetion(url,username,password);
        Paitent patient = new Paitent(connection,scanner);
        Doctor doctor = new Doctor(connection);
        while(true){
            System.out.println("Hospital Management System");
            System.out.println("1. Add Patients");
            System.out.println("2. View Patients");
            System.out.println("3. View Doctors");  
            System.out.println("4. Book Appoinments");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();

            switch(choice){
                case 1:
                    //Add Patient
                    patient.addPatient();
                Case 2:
                   //View Patient
                   patient.viewPatients();
                Case 3:
                   //View Doctors
                   doctor.viewDoctors();
                Case 4:
                   //Book Appointments
                Case 5:
                    return;  
                default;   
                    System.out.println("Enter valid choice!!!");      
            }
        
         }            
    
    }catch (SQLException e){
        e.printStackTrace();
    }
  }
    public void bookAppointment(Patient patient, Doctor doctor, Connection connection, Scanner scanner) {
    System.out.print("Enter Patient Id: ");
    int patientId = scanner.nextInt();
    System.out.print("Enter Doctor Id: ");
    int doctorId = scanner.nextInt();
    System.out.print("Enter appointment date (YYYY-MM-DD): ");
    String appointmentDate = scanner.next();
    // Check if patient and doctor exist
    if (patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)) {

        // Optional: Check if doctor is available on that date
        if (checkDoctorAvailability(doctorId, appointmentDate, connection)) {
            String appointmentQuery = "INSERT INTO appointments(patient_id, doctor_id, date) VALUES(?, ?, ?)";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
                preparedStatement.setInt(1, patientId);
                preparedStatement.setInt(2, doctorId);
                preparedStatement.setString(3, appointmentDate);

                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("✅ Appointment Booked!");
                } else {
                    System.out.println("❌ Failed to Book Appointment!");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("❌ Doctor not available on this date.");
        }

    } else {
        System.out.println("❌ Invalid Patient ID or Doctor ID.");
    }
}
public boolean checkDoctorAvailability(int doctorId, String appointmentDate, Connection connection) {
    String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND date = ?";
    try {
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, doctorId);
        preparedStatement.setString(2, appointmentDate);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            int count = resultSet.getInt(1);
            if (count == 0) {
                return true;  // Doctor is available
            } else {
                return false; // Doctor already booked
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false; // Default: not available if error occurs
}
}