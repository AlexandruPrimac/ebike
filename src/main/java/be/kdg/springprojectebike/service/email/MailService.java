package be.kdg.springprojectebike.service.email;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.repository.pdf.PdfReportRepository;
import be.kdg.springprojectebike.service.pdf.PdfReportService;
import be.kdg.springprojectebike.service.qr.QRCodeService;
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
import java.io.IOException;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailService {

    @Value("${app.base-url}")
    private String baseUrl;

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private final PdfReportService pdfReportService;
    private final QRCodeService qrCodeService;

    public void sendTestCompletedMail(Report report)
            throws MessagingException, IOException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        Customer customer = report.getTestPlannedTest().getTest().getCustomerBike().getCustomer();

        Context context = getContext(customer, report);
        String htmlContent = templateEngine.process("email/email-test-completed", context);

        helper.setTo(customer.getEmail());
        helper.setSubject("Test Completed for" + report.getTestPlannedTest().getTest().getCustomerBike().getBikeName());
        helper.setText(htmlContent, true);

        //Attach QR
        FileSystemResource file = qrCodeService.getQRCodeResource(report.getUuid());

        //Attach PDF report
        FileSystemResource reportPdf = pdfReportService.getReportAsResource(report.getUuid());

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
