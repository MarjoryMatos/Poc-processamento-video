package br.com.fiapx.videoProcessor.controller;

import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;

// import do service do projeto
import br.com.fiapx.videoProcessor.service.VideoProcessingService;


@RestController
@RequestMapping("/videos")
public class VideoController {

    private final VideoProcessingService service;

    public VideoController(VideoProcessingService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public ResponseEntity<Resource> upload(@RequestParam MultipartFile video) throws Exception {

        File zip = service.processVideo(video);

        InputStreamResource resource =
                new InputStreamResource(new FileInputStream(zip));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"frames.zip\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}

