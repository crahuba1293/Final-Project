import java.util.ArrayList;

public class AppointmentCalendar {

    // Stores all scheduled appointments
    private ArrayList<Appointment> appointments;

    // Constructor initializes the appointment list
    public AppointmentCalendar() {
        appointments = new ArrayList<>();
    }

    // Add a new appointment
    public void addAppointment(Appointment appointment) {
        
        if (appointment == null) {
            System.out.println("Cannot add an invalid appointment.");
            return;
        }

        appointments.add(appointment);
        System.out.println("Appointment added successfully.");
    }

    // Remove an appointment using its index
    public void removeAppointment(int index) {
        
        if  (index >= 0 && index < appointments.size()) {
            appointments.remove(index);
            
            System.out.println("Appointment removed successfully.");
        
        } else {
            System.out.println("Invalid appointment number.");
        }
    }

    // Display all appointments for a selected date
    public void printAppointments(String date) {
        System.out.println("\n===Appointments for " + date + " ===");
        
        boolean found = false;
        
        for (Appointment appointment : appointments) {
            
            if (appointment.getDate().equals(date)) {
                System.out.println(appointment);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No appointments found for this date.");
        }
    }

    // Display all appointments with numbered entries
    public void printAllAppointments() {
       
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        
        for (int i = 0; i < appointments.size(); i++) {

            System.out.println((i + 1) + ". " + appointments.get(i));
        }
    }

    // Return the total number of appointments
    public int getTotalAppointments() {
        return appointments.size();
    }
}