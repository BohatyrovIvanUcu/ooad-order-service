package ua.edu.ucu.apps.orders.mail;

public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\nHappy birthday and warm wishes!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
