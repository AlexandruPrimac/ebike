package be.kdg.springprojectebike.service.qr;

import be.kdg.springprojectebike.repository.qr.QRCodeRepository;
import be.kdg.springprojectebike.util.QRCodeGenerator;
import com.google.zxing.WriterException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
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

@Slf4j
@Service
@RequiredArgsConstructor
public class QRCodeService {

    private final QRCodeRepository qrCodeRepository;

    public String saveQRCode(UUID uuid) {
        return qrCodeRepository.saveQRCode(uuid);
    }

    public byte[] getQRCodeBytes(UUID uuid) throws IOException {
        return qrCodeRepository.getQRCodeBytes(uuid);
    }

    public FileSystemResource getQRCodeResource(UUID uuid) throws IOException {
        return qrCodeRepository.getQRCodeResource(uuid);
    }
}