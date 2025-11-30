package kdg.be.team13.bandit_games.gameLogging.controller;

import kdg.be.team13.bandit_games.gameLogging.service.LoggingService;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

@RestController
@RequestMapping("/api/logs")
public class LogDownloadController {

    private final LoggingService loggingService;

    public LogDownloadController(LoggingService loggingService) {
        this.loggingService = loggingService;
    }

    @GetMapping("/download/parquet")
    public ResponseEntity<InputStreamResource> downloadLogsAsParquet() throws IOException {
        File parquetFile = loggingService.exportLogsToParquet();

        InputStreamResource resource = new InputStreamResource(new FileInputStream(parquetFile));

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=ai_gameplay_logs.parquet");
        headers.add(HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate");
        headers.add(HttpHeaders.PRAGMA, "no-cache");
        headers.add(HttpHeaders.EXPIRES, "0");

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(parquetFile.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
