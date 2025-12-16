package br.com.lojaroupa.util;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailService {

    private final String username = "4be84ef9a08db4";
    private final String password = "e802fb4643dd22";

    public void enviarEmail(String destinatario, String assunto, String mensagemTexto) {
        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "sandbox.smtp.mailtrap.io");
        props.put("mail.smtp.port", "2525");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            //Monta o e-mail
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("sistema@lojaroupa.com"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject(assunto);
            message.setText(mensagemTexto);

            //Envia
            Transport.send(message);
            System.out.println("📧 E-mail enviado com sucesso via Mailtrap!");

        } catch (MessagingException e) {
            System.err.println("❌ Erro ao enviar e-mail: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    public static void main(String[] args) {
        EmailService service = new EmailService();
        service.enviarEmail("admin@teste.com", "Teste Java", "Se chegou aqui, o Mailtrap funcionou!");
    }
}