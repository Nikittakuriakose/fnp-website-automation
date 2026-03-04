package utils;
 
import javax.mail.*;
import javax.mail.internet.*;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Properties;
 
/**
* Class Name: EmailSender
* Author: Nikitta Kuriakose
* Description: Responsible for locating the latest fnp  HTML report
* and sending it via email using SMTP (Gmail). Handles SMTP property setup,
* report discovery, email composition, and dispatch.
*/
public class EmailSender {
    private static final String FROM = "nikittakuriakose534@gmail.com";
    private static final String TO   = "rizvimohdfarhan562@gmail.com, aaronthomas232200@gmail.com, hariniveerapandian1511@gmail.com, sharanmr234@gmail.com, nikittakuriakose534@gmail.com";
 
    //16-char App Password
    private static final String APP_PASSWORD = "tpkijegoiyfnrfqw";
    
 
    /**
     * Method Name: smtpProps
     * Author: Nikitta Kuriakose
     * Description: Configures and returns SMTP properties for Gmail with SSL and authentication.
     * Return Type: Properties
     * Parameters: none
     */
    private static Properties smtpProps() {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "465");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.starttls.enable", "false");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        props.put("mail.smtp.connectiontimeout", "20000");
        props.put("mail.smtp.timeout", "20000");
        props.put("mail.smtp.writetimeout", "20000");
        return props;
    }
 
    /**
     * Method Name: findReport
     * Author: Nikitta Kuriakose
     * Description: Searches the /reports directory for files matching the pattern
     * 'fnp_Report*.html' and returns the most recently modified file.
     * Return Type: File
     * Parameters: none
     */
    private static File findReport() {
        File dir = new File(System.getProperty("user.dir") + File.separator + "reports");
        System.out.println("[EmailSender] Reports dir: " + dir.getAbsolutePath());
        if (!dir.exists() || !dir.isDirectory()) return null;
        File[] matches = dir.listFiles((d, name) ->
            name.startsWith("fnp_Reports") && name.toLowerCase().endsWith(".html"));
        if (matches == null || matches.length == 0) return null;
        Arrays.sort(matches, Comparator.comparingLong(File::lastModified).reversed());
        System.out.println("[EmailSender] Latest report: " + matches[0].getName());
        return matches[0];
    }
 
    /**
     * Method Name: sendReportFile
     * Author: Nikitta Kuriakose
     * Description: Composes and sends an email with the provided HTML report file
     * as an attachment using Gmail SMTP with authentication.
     * Return Type: void
     * Parameters: File reportFile - the HTML report file to attach and send
     * Throws: Exception - if there is an error composing or sending the email
     */
    private static void sendReportFile(File reportFile) throws Exception {
        Properties props = smtpProps();
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM, APP_PASSWORD);
            }
        });
 
        session.setDebug(true); // show detailed SMTP logs
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(TO));
        message.setSubject("Selenium Test Report", "UTF-8");
 
        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText("Hi,\n\nPlease find the attached Selenium test report.\n\nRegards,\nAaron Thomas Blessen", "UTF-8");
        MimeBodyPart attachmentPart = new MimeBodyPart();
        attachmentPart.attachFile(reportFile);
        attachmentPart.setFileName(reportFile.getName());
        attachmentPart.setHeader("Content-Type", "text/html; charset=utf-8");
 
        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(textPart);
        multipart.addBodyPart(attachmentPart);
 
        message.setContent(multipart);
        Transport.send(message);
        System.out.println("[EmailSender] Email sent with report: " + reportFile.getAbsolutePath());
    }
 
    /**
     * Method Name: sendReport
     * Author: Nikitta Kuriakose
     * Description: Finds the latest 'fnp*.html' from the /reports directory
     * and sends it via email. Logs errors if no report is found or sending fails.
     * Return Type: void
     * Parameters: none
     */
    public static void sendReport() {
        try {
            File report = findReport();
            if (report == null || !report.exists()) {
                System.err.println("[EmailSender] No fnp*.html found under /reports");
                return;
            }
            sendReportFile(report);
        } catch (Exception e) {
            System.err.println("[EmailSender] Failed to send report: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
 