package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.service.pdf.PdfReportService;
import be.kdg.springprojectebike.service.qr.QRCodeService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportApiController {

    private final QRCodeService qrCodeService;
    private final PdfReportService pdfReportService;

    @GetMapping("/{uuid}/qrcode")
    public ResponseEntity<byte[]> getQRCode(@PathVariable UUID uuid) {
        try {
            byte[] qrCode = qrCodeService.getQRCodeBytes(uuid);
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_PNG)
                    .body(qrCode);
        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{uuid}/pdf")
    public ResponseEntity<byte[]> downloadReportPdf(@PathVariable UUID uuid) {
        try {
            byte[] pdfBytes = pdfReportService.getReportBytesById(uuid);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report-" + uuid + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        } catch (IllegalArgumentException | IOException e) {
            return ResponseEntity.notFound().build();
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }
}
