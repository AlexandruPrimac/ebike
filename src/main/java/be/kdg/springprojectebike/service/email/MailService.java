package be.kdg.springprojectebike.service.email;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.user.Customer;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.File;
import java.time.Instant;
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

    public void sendTestCompletedMail(Report report)
            throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        Customer customer = report.getTestPlannedTest().getTest().getCustomerBike().getCustomer();

        Context context = getContext(customer, report);
        String htmlContent = templateEngine.process("email/email-test-completed", context);

        helper.setTo(customer.getEmail());
        helper.setSubject("Test Completed " + report.getUuid());
        helper.setText(htmlContent, true);

        String imagePath = report.getQrCodeFilePath();
        String pdfPath = "pdfs/report-" + report.getUuid() + ".pdf";

        //Attach QR
        FileSystemResource file = new FileSystemResource(new File(imagePath));
        if(!file.exists()) {
            throw new MessagingException("File not found: " + imagePath);
        }

        //Attach PDF report
        FileSystemResource reportPdf = new FileSystemResource(new File(pdfPath));
        if(!reportPdf.exists()) {
            throw new MessagingException("File not found: " + pdfPath);
        }

        helper.addAttachment("qrcode.png", file);
        helper.addAttachment("report.pdf", reportPdf);

        mailSender.send(message);
        log.info("Email sent successfully to {}", customer.getEmail());
    }

    private Context getContext(Customer customer, Report report) {
        String url = baseUrl + "reports/" + report.getUuid();

        String formattedFirstName = customer.getFirstName().substring(0, 1).toUpperCase()
                + customer.getFirstName().substring(1).toLowerCase();

        String formattedLastName = customer.getLastName().substring(0, 1).toUpperCase()
                + customer.getLastName().substring(1).toLowerCase();

        String bikeName = report.getTestPlannedTest().getTest().getCustomerBike().getBikeName();
        String location = report.getTestPlannedTest().getTest().getLocation().getWorkshopName();
        Instant date = report.getCreatedAt();

        Map<String, Object> variables = new HashMap<>();
        variables.put("name", formattedFirstName + " " + formattedLastName);
        variables.put("link", url);
        variables.put("bikeName", bikeName);
        variables.put("location", location);
        variables.put("date", date);
        variables.put("websiteUrl", baseUrl);
        variables.put("contactUrl", baseUrl + "#contact");

        Context context = new Context();
        context.setVariables(variables);
        return context;
    }

}
