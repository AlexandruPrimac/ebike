package be.kdg.springprojectebike.service.email;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailService {


    @Value("${app.base-url}")
    private String baseUrl;

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public void sendTestCompletedMail(String to)
            throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        UUID uuid = UUID.randomUUID();
        String url = baseUrl + "reoprt/" + uuid;

        Map<String, Object> variables = new HashMap<>();
        variables.put("name", "Tanguy");
        variables.put("link", url);

        Context context = new Context();
        context.setVariables(variables);
        String htmlContent = templateEngine.process("email/email-test-completed", context);

        helper.setTo(to);
        helper.setSubject("Test Completed " + uuid);
        helper.setText(htmlContent, true);

        mailSender.send(message);
    }

}
