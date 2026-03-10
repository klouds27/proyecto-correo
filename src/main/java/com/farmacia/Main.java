package com.farmacia;

import jakarta.mail.MessagingException;

public class Main {
    public static void main(String[] args) {
        
        final String gmailSmtpHost = "smtp.gmail.com";
        final String gmailTlsPort = "587"; // TLS

        // remitente
        final String user = "adolfogonzpe@gmail.com"; 
        
        
        final String pass = "unra kcos kefo savo"; 

        // instancia del cliente
        GmailClient mailClient = new GmailClient(gmailSmtpHost, gmailTlsPort);

        // configurar el mensaje
        mailClient.setSender(user);
        mailClient.addRecipient("adolfgon27@gmail.com"); 
        mailClient.setSubject("Notificacion de Stock - Farmacia S.A.");
        mailClient.setMailText("Este es un mensaje automatico para informarle sobre el estado del stock.\n\n" +
                               "El producto 'Ibuprofeno 600mg' está por debajo del mínimo.\n\n" +
                               "Saludos,\n" +
                               "Sistema de Gestión de Farmacia.");

        try {
            // correo usando autenticación TLS 
            System.out.println("Intentando enviar correo con TLS...");
            mailClient.sendUsingTLSAuthentication(user, pass);
            System.out.println("¡Correo enviado con éxito!");

        } catch (MessagingException e) {
            System.err.println("Error al enviar el correo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}