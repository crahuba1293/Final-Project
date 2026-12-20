public class TestCalendar {
    
    public static void main(String[] args) {
        
        AppointmentCalendar calendar = new AppointmentCalendar();

        Appointment a1 = new Appointment("2023/11/02", "10:30", "11:30", "Dentist Appointment");
        Appointment a2 = new Appointment("2023/11/27", "18:30", "20:30", "CSC272 Class");
        
        calendar.addAppointment(a1);
        calendar.addAppointment(a2);

        calendar.printAppointments("2023/11/02");

        calendar.removeAppointment(0);
        
        calendar.printAppointments("2023/11/27");
    }
}