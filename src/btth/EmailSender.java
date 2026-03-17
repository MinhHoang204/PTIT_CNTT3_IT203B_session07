package btth;

class EmailSender implements Notification {
    public void sendEmail(String email, String message) {
        System.out.println("Đã gửi Email tới: " + email);
    }
}