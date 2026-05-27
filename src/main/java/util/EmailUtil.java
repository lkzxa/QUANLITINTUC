package util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.List;
import java.util.Properties;

public class EmailUtil {

    private static final String SMTP_HOST     = "smtp.gmail.com";
    private static final String SMTP_PORT     = "587";
    private static final String FROM_EMAIL    = System.getenv("SMTP_FROM_EMAIL");
    private static final String FROM_PASSWORD = System.getenv("SMTP_APP_PASSWORD");

    public static void sendNewsNotification(List<String> toEmails, String newsTitle,
                                             String newsSummary, String newsLink) {
        if (toEmails == null || toEmails.isEmpty()) {
            System.out.println("[EMAIL] Không có subscriber nào.");
            return;
        }

        if (FROM_EMAIL == null || FROM_EMAIL.isBlank()
                || FROM_PASSWORD == null || FROM_PASSWORD.isBlank()) {
            System.out.println("[EMAIL] Chưa cấu hình SMTP_FROM_EMAIL hoặc SMTP_APP_PASSWORD.");
            return;
        }

        System.out.println("[EMAIL] Bắt đầu gửi tới: " + toEmails);

        Properties props = new Properties();
        props.put("mail.smtp.auth",              "true");
        props.put("mail.smtp.starttls.enable",   "true");
        props.put("mail.smtp.host",              SMTP_HOST);
        props.put("mail.smtp.port",              SMTP_PORT);
        props.put("mail.smtp.ssl.trust",         SMTP_HOST);
        props.put("mail.smtp.connectiontimeout", "15000");
        props.put("mail.smtp.timeout",           "15000");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, FROM_PASSWORD);
            }
        });
        session.setDebug(false);

        // Gửi ĐỒNG BỘ để test (thấy lỗi ngay)
        for (String toEmail : toEmails) {
            try {
                System.out.println("[EMAIL] Đang gửi tới: " + toEmail + " ...");

                MimeMessage msg = new MimeMessage(session);
                msg.setFrom(new InternetAddress(FROM_EMAIL, "XYZ News", "UTF-8"));
                msg.setRecipients(MimeMessage.RecipientType.TO, InternetAddress.parse(toEmail));
                msg.setSubject("Tin tức mới: " + newsTitle, "UTF-8");

                String body = "<html><body style='font-family:Arial,sans-serif;max-width:600px;margin:auto;'>"
                        + "<div style='background:#2980b9;padding:20px;text-align:center;'>"
                        + "<h1 style='color:white;margin:0;'>XYZ News</h1></div>"
                        + "<div style='padding:24px;border:1px solid #ddd;'>"
                        + "<h2 style='color:#2c3e50;'>" + newsTitle + "</h2>"
                        + "<p style='color:#555;'>" + newsSummary + "</p>"
                        + "<a href='" + newsLink + "' style='display:inline-block;background:#2980b9;"
                        + "color:white;padding:12px 24px;text-decoration:none;border-radius:4px;'>"
                        + "Đọc bài viết</a></div>"
                        + "<p style='font-size:12px;color:#999;text-align:center;'>"
                        + "Bạn nhận email này vì đã đăng ký nhận tin từ XYZ News.</p>"
                        + "</body></html>";

                msg.setContent(body, "text/html; charset=UTF-8");
                Transport.send(msg);
                System.out.println("[EMAIL] ✓ Gửi thành công tới: " + toEmail);

            } catch (AuthenticationFailedException e) {
                System.err.println("[EMAIL] ✗ Sai mật khẩu/App Password: " + e.getMessage());
            } catch (MessagingException e) {
                System.err.println("[EMAIL] ✗ Lỗi SMTP: " + e.getMessage());
                e.printStackTrace();
            } catch (Exception e) {
                System.err.println("[EMAIL] ✗ Lỗi: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
