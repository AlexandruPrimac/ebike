package be.kdg.springprojectebike.service.util;

import be.kdg.springprojectebike.util.QRCodeGenerator;
import com.google.zxing.WriterException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class QRCodeService {
    private static final Logger logger = LoggerFactory.getLogger(QRCodeService.class);
    private static final String QR_CODE_DIRECTORY = "qr-codes";
    private static final String QR_CODE_PREFIX = "test-";
    private static final String QR_CODE_EXTENSION = ".png";

    private final QRCodeGenerator qrCodeGenerator;

    @Value("${app.base-url}")
    private String baseUrl;

    public QRCodeService(QRCodeGenerator qrCodeGenerator) {
        this.qrCodeGenerator = qrCodeGenerator;
        initializeStorageDirectory();
    }

    private void initializeStorageDirectory() {
        try {
            Path directoryPath = Paths.get(QR_CODE_DIRECTORY);
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
                logger.info("Created QR code storage directory at: {}", directoryPath.toAbsolutePath());
            }
        } catch (IOException e) {
            logger.error("Failed to initialize QR code storage directory", e);
            throw new RuntimeException("Failed to initialize QR code storage directory", e);
        }
    }

    public String saveQRCode(UUID uuid) {
        try {
            String url = baseUrl + "tests/" + uuid;
            String fileName = QR_CODE_PREFIX + uuid + QR_CODE_EXTENSION;
            String filePath = QR_CODE_DIRECTORY + File.separator + fileName;

            // Generate the QR code image
            BufferedImage qrCodeImage = qrCodeGenerator.generateQRCodeImage(url, 250, 250);

            // Save the QR code image
            File qrCodeFile = new File(filePath);
            ImageIO.write(qrCodeImage, "PNG", qrCodeFile);

            logger.debug("QR code saved to {}", qrCodeFile.getAbsolutePath());
            return filePath;
        } catch (WriterException | IOException e) {
            logger.error("Failed to generate or save QR code for UUID: {}", uuid, e);
            throw new RuntimeException("Failed to generate or save QR code", e);
        }
    }

    public byte[] getQRCodeBytes(String uuid) throws IOException {
        String fileName = QR_CODE_PREFIX + uuid + QR_CODE_EXTENSION;
        Path filePath = Paths.get(QR_CODE_DIRECTORY, fileName);

        if (!Files.exists(filePath)) {
            logger.warn("QR code not found for UUID: {}", uuid);
            throw new IOException("QR code not found for UUID: " + uuid);
        }

        return FileCopyUtils.copyToByteArray(filePath.toFile());
    }
}