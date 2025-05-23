package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.service.email.MailService;
import be.kdg.springprojectebike.service.pdf.PdfReportService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/mail")
@RequiredArgsConstructor
public class EmailApiController {

    private final MailService mailService;
    private final PdfReportService pdfReportService;

    @PostMapping("/html/{email}")
    public ResponseEntity<String> sendTestCompletedMail(@PathVariable String email) throws MessagingException {
        //ailService.sendTestCompletedMail(email, );
        return ResponseEntity.ok("HTML email sent");
    }

    @PostMapping("/pdf/{uuid}")
    public ResponseEntity<String> sendTestCompletedMail(@PathVariable UUID uuid) throws Exception {
        pdfReportService.generatePdf(uuid);
        return ResponseEntity.ok("PDF generated sent");
    }

}
