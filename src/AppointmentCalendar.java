import java.util.ArrayList;

public class AppointmentCalendar {
    
    private ArrayList<Appointment> appointments;

    public AppointmentCalendar() {
        appointments = new ArrayList<>();
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("Appointment added.");
    }

    public void removeAppointment(int index) {
        
        if (index >= 0 && index < appointments.size()) {
            appointments.remove(index);
            System.out.println("Appointment removed.");
        } else {
            System.out.println("Invalid appointment number.");
        }
    }

    public void printAppointments(String date) {

        System.out.println("\nAppointments for " + date);

        for (Appointment appointment : appointments) {

            if (appointment.getDate().equals(date)) {
                System.out.println(appointment);
            }
        }
    }
}
