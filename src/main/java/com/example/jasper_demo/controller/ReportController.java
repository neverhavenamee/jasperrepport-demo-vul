package com.example.jasper_demo.controller;

import com.example.jasper_demo.common.exception.FormatReportTemplateException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JRDesignFrame;
import net.sf.jasperreports.engine.design.JRDesignTextField;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.google.common.io.ByteSource;

@Controller
public class ReportController {

    @RequestMapping({ "/" })
    public String greeting() {
        return "report";
    }

    private static final String REGEX = "^ReportUtils\\.(?:(?:subStringFunc\\(.{1,35}\\,\\s?[0-9\"]{1,5}\\s?\\,\\s?[0-9\"]{1,5}\\)$)|"
            +
            "(?:replaceFunc\\(.{1,35}\\,\\s?[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠ...]{1,15}\\s?\\,\\s?[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠ...]{1,15}\\s?\\)$)|"
            +
            "(?:concatFunc\\([a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠ...]{1,35}\\,\\s?(?:[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠ...\",])+\\s?\\)$)|"
            +
            "(?:upperCaseFunc\\([^()!@#%^&_=,|?.]{1,35}\\)$)|" +
            "(?:lowerCaseFunc\\([^()!@#%^&_=,|?.]{1,35}\\)$)|" +
            "(?:comparisonFunc\\([^()!@#%^&_=,|?.><]{1,35}\\,[^()!@#%^&_=,|?.><]{1,35}\\,\\s?[\"=!><]{2,4}\\s?\\,[^()!@#%^&_=,|?.><]{1,35}\\,[^()!@#%^&_=,|?.><]{1,35}\\)$))";

    @PostMapping(value = { "/upload-report" }, consumes = { "multipart/form-data" })
    public ResponseEntity<byte[]> createConsultReportTemplate(
            @RequestParam("file") MultipartFile templateFile) throws URISyntaxException, IOException, JRException {

        if (templateFile == null || templateFile.isEmpty()
                || !templateFile.getOriginalFilename().endsWith(".jrxml")
                || templateFile.getSize() > 900000L) {
            return ResponseEntity.ok().body("Try again, please select a jrxml file.".getBytes());
        }

        byte[] reportBytes;
        // try {
        // reportBytes = generateReport(templateFile);
        // } catch (Exception e) {
        // return ResponseEntity.ok().body("Your file is not valid.".getBytes());
        // }

        try {
            validateExpressionJavaLanguage(templateFile);

            reportBytes = generateReport(templateFile);
        } catch (FormatReportTemplateException fre) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(("Invalid template: " + fre.getMessage()).getBytes());
        } catch (Exception e) {
            return ResponseEntity.ok().body("Your file is not valid.".getBytes());
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "report.pdf");
        headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");

        return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);
    }

    private byte[] generateReport(MultipartFile templateFile) throws JRException, IOException {
        InputStream jasperStream = templateFile.getInputStream();
        JasperDesign jasperDesign = JRXmlLoader.load(jasperStream);

        Map<String, Object> params = new HashMap<>();
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public static void validateExpressionJavaLanguage(MultipartFile file) throws JRException, IOException {
        if (file.isEmpty())
            return;

        InputStream targetStream = ByteSource.wrap(file.getBytes()).openStream();
        JasperDesign jasperDesign = JRXmlLoader.load(targetStream);

        JRVariable[] jrVariables = jasperDesign.getVariables();
        for (JRVariable jrVariable : jrVariables) {
            if (jrVariable.getName().equalsIgnoreCase("logo"))
                return;
            checkExpression(jrVariable.getExpression());
        }

        JRBand[] jrBands = jasperDesign.getAllBands();
        for (JRBand band : jrBands) {
            JRElement[] element = band.getElements();
            for (JRElement jrElement : element) {
                if (jrElement instanceof JRDesignTextField) {
                    checkExpression(((JRDesignTextField) jrElement).getExpression());
                } else if (jrElement instanceof JRDesignFrame) {
                    List<JRChild> childs = ((JRDesignFrame) jrElement).getChildren();
                    for (JRChild child : childs) {
                        if (child instanceof JRDesignTextField) {
                            checkExpression(((JRDesignTextField) child).getExpression());
                        }
                    }
                }
            }
        }
    }

    public static void checkExpression(JRExpression jrExpression) throws FormatReportTemplateException {
        if (jrExpression != null) {
            Pattern pattern = Pattern.compile(REGEX, Pattern.CASE_INSENSITIVE);
            String fullChunkText = "";
            int count = 0;

            if (jrExpression.getChunks().length > 1) {
                for (JRExpressionChunk chunk : jrExpression.getChunks()) {
                    fullChunkText = fullChunkText.concat(chunk.getText());
                    count++;
                }
                if (count == jrExpression.getChunks().length &&
                        !acceptKeyParameter().contains(fullChunkText) &&
                        !acceptExpression().contains(fullChunkText) &&
                        !pattern.matcher(fullChunkText).matches()) {
                    throw new FormatReportTemplateException(
                            "Mẫu kết quả có biểu thức tính toán không phù hợp 1. Vui lòng kiểm tra lại");
                }
            } else {
                for (JRExpressionChunk chunk : jrExpression.getChunks()) {
                    if (!acceptKeyParameter().contains(chunk.getText()) &&
                            !acceptExpression().contains(chunk.getText()) &&
                            !pattern.matcher(chunk.getText()).matches()) {
                        throw new FormatReportTemplateException(
                                "Mẫu kết quả có biểu thức tính toán không phù hợp 2. Vui lòng kiểm tra lại");
                    }
                }
            }
        }
    }

    public static List<String> acceptKeyParameter() {
        return Arrays.asList("param1", "param2", "param3", "param4", "currentDay");
    }

    public static List<String> acceptExpression() {
        return Arrays.asList(
                "new java.lang.Integer(1)",
                "new SimpleDateFormat(\"yyyy\").format(new Date())",
                "new SimpleDateFormat(\"MM\").format(new Date())",
                "new SimpleDateFormat(\"DD\").format(new Date())",
                "new SimpleDateFormat(\"dd\").format(new Date())",
                "new SimpleDateFormat(\"HH\").format(new Date())",
                "new SimpleDateFormat(\"HH:mm\").format(new Date())",
                "new SimpleDateFormat(\"mm\").format(new Date())",
                ".toUpperCase()",
                ".toLowerCase()");
    }
}
