// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 4: Abstraction (test program)

public class NotificationTest {

    public static void main(String[] args) {
        // 20 characters repeated 10 times gives a 200 character message
        String longMessage = "Exams begin Monday. ".repeat(10);

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to 2 pm"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This one has a bad number"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your course registration closes this Friday"));
        service.add(new EmailNotification("ama.at.ug", "This one has a bad address"));
        service.add(new PushNotification("tok_abc12345", "Results are out"));
        service.add(new PushNotification("tok_1", "This one has a short token"));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        System.out.println("--- Send all ---");
        double total = service.sendAll();

        System.out.println("--- Total cost ---");
        System.out.printf("Total (expect 0.05 + 0.10 = 0.15): GHS %.2f%n", total);

        System.out.println("--- Schedule all ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}
