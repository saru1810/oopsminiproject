package model;


public class Schedule {
    private int id;
    private int facultyId;
    private String date;
    private String timeSlot;
    private String subject;
    private String venue;

    public Schedule(int id, int facultyId, String date, String timeSlot, String subject, String venue) {
        this.id = id;
        this.facultyId = facultyId;
        this.date = date;
        this.timeSlot = timeSlot;
        this.subject = subject;
        this.venue = venue;
    }

    // Getters
    public int getId() { return id; }
    public int getFacultyId() { return facultyId; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
    public String getSubject() { return subject; }
    public String getVenue() { return venue; }
}

