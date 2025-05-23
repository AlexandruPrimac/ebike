package be.kdg.springprojectebike.repository.pdf;

import jakarta.mail.MessagingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Repository
public class PdfReportRepository {

    private static final String PDF_DIRECTORY = "pdfs";
    private static final String PDF_PREFIX = "report-";
    private static final String PDF_EXTENSION = ".pdf";

    public PdfReportRepository() {
        initializeStorageDirectory();
    }

    private void initializeStorageDirectory() {
        try {
            Path directoryPath = Paths.get(PDF_DIRECTORY);
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
                log.info("Created PDF storage directory at: {}", directoryPath.toAbsolutePath());
            }
        } catch (IOException e) {
            log.error("Failed to initialize PDF code storage directory", e);
            throw new RuntimeException("Failed to initialize PDF storage directory", e);
        }
    }

    public FileSystemResource getReportAsResource(UUID uuid) throws MessagingException {
        String fileName = PDF_PREFIX + uuid + PDF_EXTENSION;
        Path pdfPath = Paths.get(PDF_DIRECTORY, fileName);
        FileSystemResource reportPdf = new FileSystemResource(pdfPath.toFile());

        if (!reportPdf.exists()) {
            throw new MessagingException("File not found: " + pdfPath.toAbsolutePath());
        }

        return reportPdf;
    }

    public byte[] getReportAsBytes(UUID uuid) throws MessagingException {
        Path pdfPath = getReportPdfPath(uuid);

        if (!Files.exists(pdfPath)) {
            throw new MessagingException("File not found: " + pdfPath.toAbsolutePath());
        }

        try {
            return Files.readAllBytes(pdfPath);
        } catch (IOException e) {
            throw new MessagingException("Failed to read PDF file: " + pdfPath.toAbsolutePath(), e);
        }
    }



    public Path getReportPdfPath(UUID uuid) {
        String fileName = PDF_PREFIX + uuid + PDF_EXTENSION;
        return Paths.get(PDF_DIRECTORY, fileName);
    }

}
