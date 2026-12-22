public class NotificationTest {

    public static void main(String[] args) {

        NotificationService serv = new NotificationService();

        serv.add(new SmsNotification("0248889990", "Sent GHc 0.50"));
        serv.add(new EmailNotification("someone@gmail.com", "Rejected goal"));
        serv.add(new PushNotification("tok_1234", "tiktok?"));

        serv.add(new SmsNotification("1234567890", "number?"));

        String msg = "I wanna wish you a Merry Christmas, I wanna wish you a Merry Christmas. ".repeat(6);
        serv.add(new SmsNotification("0123456789", msg));

        double cost = serv.sendAll();

        System.out.printf("Total Cost: GHc %.2f%n", cost);

        serv.ScheduleAll("25th December, 2026 00:00");

    }

    //Notification notification = new Notification("0248889990", "Hello");

}
