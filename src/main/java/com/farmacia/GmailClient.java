package com.farmacia;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class GmailClient {

    private final String host;
    private final String port;
    private String sender;
    private final List<String> recipientsList = new ArrayList<>();
    private String subject;
    private String bodyText;

    public GmailClient(String host, String port) {
        this.host = host;
        this.port = port;
    }

    public void addRecipient(String recipient) {
        this.recipientsList.add(recipient);
    }

    public void addRecipients(String[] recipients) {
        this.recipientsList.addAll(List.of(recipients));
    }

    public void setSender(String psender) {
        this.sender = psender;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setMailText(String pbody) {
        this.bodyText = pbody;
    }

    public void sendUsingSSLAuthentication(final String user, final String pass) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, pass);
            }
        });

        sendMessage(session);
    }

    public void sendUsingTLSAuthentication(final String user, final String pass) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, pass);
            }
        });

        sendMessage(session);
    }

    public void send() throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);

        Session session = Session.getInstance(props);

        sendMessage(session);
    }

    private void sendMessage(Session session) throws MessagingException {
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(this.sender));

        InternetAddress[] addressTo = new InternetAddress[recipientsList.size()];
        for (int i = 0; i < recipientsList.size(); i++) {
            addressTo[i] = new InternetAddress(recipientsList.get(i));
        }
        message.setRecipients(Message.RecipientType.TO, addressTo);

        message.setSubject(this.subject);
        message.setText(this.bodyText);

        Transport.send(message);
        System.out.println("Correo enviado con éxito a " + recipientsList);
    }
}