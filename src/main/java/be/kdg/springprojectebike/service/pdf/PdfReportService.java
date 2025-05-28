package be.kdg.springprojectebike.service.pdf;

import be.kdg.springprojectebike.controller.viewmodel.FunctionalOperationTestViewModel;
import be.kdg.springprojectebike.controller.viewmodel.VisualInspectionTestViewModel;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.report.ResultOverview;
import be.kdg.springprojectebike.domain.test.FunctionalOperationTest;
import be.kdg.springprojectebike.domain.test.VisualInspectionTest;
import be.kdg.springprojectebike.repository.pdf.PdfReportRepository;
import be.kdg.springprojectebike.repository.report.ReportRepository;
import be.kdg.springprojectebike.repository.test.FunctionalOperationTestRepository;
import be.kdg.springprojectebike.repository.test.VisualInspectionTestRepository;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@Slf4j
@Service
@RequiredArgsConstructor
public class PdfReportService {

    private static final String TEMPLATE_NAME = "pdf/pdf-report-template";


    private final TemplateEngine templateEngine;
    private final PdfReportRepository pdfReportRepository;

    //Temp
    private final ReportRepository reportRepository;
    private final VisualInspectionTestRepository visualInspectionTestRepository;
    private final FunctionalOperationTestRepository functionalOperationRepository;


    public FileSystemResource getReportAsResource(UUID uuid) throws MessagingException {
        return  pdfReportRepository.getReportAsResource(uuid);
    }


    public byte[] getReportBytesById(UUID uuid) throws IOException, MessagingException {
        return pdfReportRepository.getReportAsBytes(uuid);
    }

    public void generatePdf(UUID uuid) throws Exception {
        //Temp
        Report report = reportRepository.findById(uuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        Context context = getContext(report);

        String html = templateEngine.process(TEMPLATE_NAME, context);
        Path outputPath = pdfReportRepository.getReportPdfPath(report.getUuid());

        try (OutputStream os = new FileOutputStream(outputPath.toFile())) {
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(os);
        }

        log.info("PDF generated at: {}", outputPath.toAbsolutePath());
    }

    private Context getContext(Report report) {
        Map<String, Object> variables = new HashMap<>();

        //General Info
        variables.put("uuid", report.getUuid());
        variables.put("location", report.getTestPlannedTest().getTest().getLocation().getWorkshopName());
        variables.put("date", report.getCreatedAt());
        variables.put("grade", report.getScore().getGrade());
        variables.put("score", report.getScore().getScore());

        //Identification
        CustomerBike customerBike = report.getTestPlannedTest().getTest().getCustomerBike();
        Bike bike = customerBike.getBike();

        variables.put("brand", bike.getBrandName());
        variables.put("type", bike.getModelName());
        variables.put("frameNumber", customerBike.getFrameNumber());
        variables.put("bikeSize", customerBike.getBikeSize());
        variables.put("mileage", customerBike.getOdometerReading());
        variables.put("driveType", bike.getDriveType().getDisplayName());
        variables.put("gearName", bike.getGearSystem().getGearName());
        variables.put("gearType", bike.getGearSystem().getGearType());
        variables.put("motorType", bike.getMotor().getMotorType());
        variables.put("maxAssist", bike.getMotor().getMaxAssistance());
        variables.put("nominalMotorPower", bike.getMotor().getNominalMotorPower());
        variables.put("maxPower", bike.getMotor().getMaxMotorPower());
        variables.put("motorTorque", bike.getMotor().getMotorTorque());
        variables.put("batteryCapacity", customerBike.getBattery().getCapacity());

        //Visual Inspection
        List<VisualInspectionTest> viTest = visualInspectionTestRepository.findByTestUuid(report.getTestPlannedTest().getTest().getUuid());
        variables.put("visualInspection", VisualInspectionTestViewModel.fromList(viTest));

        //Test Results Overview
        ResultOverview ro = report.getResultOverview();
        variables.put("resultOverview", ro);

        //Battery Test
        variables.put("batteryTest", report.getBatteryTestMax());

        //Nominal Load Test
        variables.put("nominalLoadTest", report.getNominalLoadTest());

        //Bearing Test
        variables.put("bearingTest", report.getBearingTest());

        //Functional Operation
        List<FunctionalOperationTest> fo = functionalOperationRepository.findByTestUuid(report.getTestPlannedTest().getTest().getUuid());
        variables.put("functionalOperations", FunctionalOperationTestViewModel.fromList(fo));

        //QR Code
        String relativePath = report.getQrCodeFilePath();
        File file = new File(relativePath);
        String absolutePath = file.getAbsolutePath().replace("\\", "/");

        String qrCodeUri = "file:///" + absolutePath;
        variables.put("qrCode", qrCodeUri);


        Context context = new Context();
        context.setVariables(variables);

        return context;
    }
}
