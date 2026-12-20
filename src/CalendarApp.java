import java.util.Scanner;

public class CalendarApp {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        AppointmentCalendar calendar = new AppointmentCalendar();

        boolean running = true;

        while (running) {

            System.out.println("\n=== Appointment Calendar ===");
            System.out.println("1. Add Appointment");
            System.out.println("2. Remove Appointment");
            System.out.println("3. View Appointments by Date");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Date (YYYY/MM/DD): ");
                    String date = scanner.nextLine();

                    System.out.print("Start Time (HH:MM): ");
                    String start = scanner.nextLine();

                    System.out.print("End Time (HH:MM): ");
                    String end = scanner.nextLine();

                    System.out.print("Description: ");
                    String description = scanner.nextLine();
                    try {
                    Appointment appointment = new Appointment(date, start, end, description);

                    calendar.addAppointment(appointment);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case "2":

                    //Show appointments before asking which ones to remove
                    calendar.printAllAppointments();

                    System.out.print("Appointment number to remove: ");
                    try {
                        int number = Integer.parseInt(scanner.nextLine());
                        
                        // Converts the displayed numbers to an Arraylist index
                        calendar.removeAppointment(number - 1);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                    break;

                case "3":
                    System.out.print("Enter date (YYYY/MM/DD): ");
                    String selectedDate = scanner.nextLine();

                    calendar.printAppointments(selectedDate);
                    break;

                case "4":
                    running = false;
                    System.out.println("Exiting Appointment Calendar.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
        scanner.close();
    }
}