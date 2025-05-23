package be.kdg.springprojectebike.repository.qr;

import be.kdg.springprojectebike.util.QRCodeGenerator;
import com.google.zxing.WriterException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Repository;
import org.springframework.util.FileCopyUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Repository
public class QRCodeRepository {

    private static final String QR_CODE_DIRECTORY = "qr-codes";
    private static final String QR_CODE_PREFIX = "test-";
    private static final String QR_CODE_EXTENSION = ".png";

    @Value("${app.base-url}")
    private String baseUrl;

    public QRCodeRepository() {
        initializeStorageDirectory();
    }

    private void initializeStorageDirectory() {
        try {
            Path directoryPath = Paths.get(QR_CODE_DIRECTORY);
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
                log.info("Created QR code storage directory at: {}", directoryPath.toAbsolutePath());
            }
        } catch (IOException e) {
            log.error("Failed to initialize QR code storage directory", e);
            throw new RuntimeException("Failed to initialize QR code storage directory", e);
        }
    }

    public String saveQRCode(UUID uuid) {
        try {
            String url = baseUrl + "tests/" + uuid;
            String fileName = QR_CODE_PREFIX + uuid + QR_CODE_EXTENSION;
            String filePath = QR_CODE_DIRECTORY + File.separator + fileName;

            // Generate the QR code image
            BufferedImage qrCodeImage = QRCodeGenerator.generateQRCodeImage(url, 250, 250);

            // Save the QR code image
            File qrCodeFile = new File(filePath);
            ImageIO.write(qrCodeImage, "PNG", qrCodeFile);

            log.debug("QR code saved to {}", qrCodeFile.getAbsolutePath());
            return filePath;
        } catch (WriterException | IOException e) {
            log.error("Failed to generate or save QR code for UUID: {}", uuid, e);
            throw new RuntimeException("Failed to generate or save QR code", e);
        }
    }

    public byte[] getQRCodeBytes(UUID uuid) throws IOException {
        Path filePath = getQRCodePathIfExists(uuid);
        return Files.readAllBytes(filePath);
    }

    public FileSystemResource getQRCodeResource(UUID uuid) throws IOException {
        Path qrCodePath = getQRCodePathIfExists(uuid);
        FileSystemResource resource = new FileSystemResource(qrCodePath.toFile());

        if (!resource.exists()) {
            throw new IOException("QR Code file not found: " + qrCodePath.toAbsolutePath());
        }

        return resource;
    }

    private Path getQRCodePathIfExists(UUID uuid) throws IOException {
        String fileName = QR_CODE_PREFIX + uuid + QR_CODE_EXTENSION;
        Path filePath = Paths.get(QR_CODE_DIRECTORY, fileName);

        if (!Files.exists(filePath)) {
            log.warn("QR code not found for UUID: {}", uuid);
            throw new IOException("QR code not found for UUID: " + uuid);
        }

        return filePath;
    }
}
