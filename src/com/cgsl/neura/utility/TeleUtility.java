package com.cgsl.neura.utility;

import java.util.Date;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
public class TeleUtility
{
    private static TeleUtility instance;
    
 
    public static TeleUtility getInstance() {
        if (TeleUtility.instance == null) {
        	TeleUtility.instance = new TeleUtility();
        }
        return TeleUtility.instance;
    }
    public boolean sendEmailToPatient(String s, String email,String patId) {
        boolean flag = false;
        try {
        	
                System.out.println("\n 1st ===> Setup SMTP Mail Server Properties..!");
                String host = "ns23.interactivedns.com";
                final String user = "anusha.y@cgslimited.com";
                final String password = "9H1fzl@Gbylz";// change accordingly
                Properties props = new Properties();
                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.host", host);
                props.put("mail.smtp.socketFactory.port", "465");
                props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
                

                System.out.println("\n\n 2nd ===> Get Mail Session..");
                Authenticator auth = new Authenticator() {
                        public PasswordAuthentication getPasswordAuthentication() {
                                return new PasswordAuthentication(user, password);
                        }
                };
                Session session = Session.getInstance(props, auth);
              String emailMessage = "<p>Dear Sir/Madam," + "<br>The doctor has initiated the session. Kindly join at your earliest convenience using the link below:"
                        + "<p><a href=https://199.166.155.90:8443/JIMS_Local/video.html#" + s + ">https://199.166.155.90:8443/JIMS_Local/video.html#" + s + "</a>"+"<br>Session ID:"+patId+"";
       	
                // Create a default MimeMessage object.
                MimeMessage message = new MimeMessage(session);
                try {
                        // ---------------------------------------------
                        // Set From: header field of the header.
                        message.setFrom(new InternetAddress(user));
                        // ---------------------------------------------
                        message.setRecipients(Message.RecipientType.TO,
                	            InternetAddress.parse(email));
                        message.setSubject("Consultation Link");
                        // Now set the date to actual message
                        message.setSentDate(new Date());
                        // Now set the actual message
                        BodyPart messageBodyPart = new MimeBodyPart();
                        messageBodyPart.setContent(emailMessage,"text/html");
                        
                        Multipart multipart = new MimeMultipart();
                        multipart.addBodyPart(messageBodyPart);
    				    message.setContent(multipart);
    				    
                        System.out.println("\n\n 3rd ===> Get Session and Send Mail");
                        // Send message
                        Transport transport = session.getTransport("smtp");
                        transport.connect(host, 465, user, password);
                        transport.sendMessage(message, message.getAllRecipients());
                        transport.close();
                        System.out.println("Mail Sent Successfully....");
                        flag=true;
                } catch (AddressException ae) {
                        ae.printStackTrace();
                } catch (MessagingException me) {
                        me.printStackTrace();
                }
        } catch (Exception e) {
                e.printStackTrace();
        }
        return flag;
    }
}

