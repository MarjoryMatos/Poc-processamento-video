package br.com.fiapx.videoProcessor.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;

import br.com.fiapx.videoProcessor.util.VideoFrameExtractor;
import br.com.fiapx.videoProcessor.util.ZipUtil;


@Service
public class VideoProcessingService {

    public File processVideo(MultipartFile video) throws Exception {

        File tempVideo = File.createTempFile("video", ".mp4");
        video.transferTo(tempVideo);

        File framesDir = Files.createTempDirectory("frames").toFile();

        VideoFrameExtractor.extractFrames(tempVideo, framesDir);

        File zip = File.createTempFile("frames", ".zip");
        ZipUtil.zipDirectory(framesDir, zip);

        return zip;
    }
}
