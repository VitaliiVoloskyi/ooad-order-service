package ua.edu.ucu.apps.orders.mail;

/** Birthday letter: the subject contains "birthday", the body starts with the greeting. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday from all of us at the Flower Store! "
                + "May your year be full of flowers.\n\nThe Flower Store";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
