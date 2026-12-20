public class Appointment {
    private String date;
    private String startTime;
    private String endTime;
    private String description;

    public Appointment(String date, String startTime, String endTime, String description) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return description + " " + date + " " + startTime + " " + endTime;
    }
}