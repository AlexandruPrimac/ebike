package be.kdg.springprojectebike.service.util;

import be.kdg.springprojectebike.util.QRCodeGenerator;
import com.google.zxing.WriterException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class QRCodeService {

    private static final Logger logger = LoggerFactory.getLogger(QRCodeService.class);

    private final QRCodeGenerator qrCodeGenerator;

    @Value("${app.base-url}")
    private String baseUrl;

    public QRCodeService(QRCodeGenerator qrCodeGenerator) {
        this.qrCodeGenerator = qrCodeGenerator;
    }

    public String saveQRCode(UUID uuid) {
        try {

            String url = baseUrl + "tests/" + uuid;
            String filePath = "qr-codes/test-" + uuid + ".png";

            // Generate the QR code image
            BufferedImage qrCodeImage = qrCodeGenerator.generateQRCodeImage(url, 250, 250);

            // Create the file object
            File qrCodeFile = new File(filePath);

            // Ensure the parent directory exists
            File parentDir = qrCodeFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }

            // Save the QR code image to the specified file path
            ImageIO.write(qrCodeImage, "PNG", qrCodeFile);

            logger.debug("QR code saved to {}", qrCodeFile.getAbsolutePath());
            return filePath;
        } catch (WriterException | IOException e) {
            throw new RuntimeException("Failed to generate or save QR code", e);
        }
    }
}