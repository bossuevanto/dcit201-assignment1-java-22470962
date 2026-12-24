public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your exam timetable has been published."));
        service.add(new PushNotification("tok_abc12345", "Assignment deadline is Friday."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543", "Reminder: register your courses. ".repeat(6)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}