package com.example.agechecker.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class VideoController {

    @GetMapping("/api/videos")
    public List<Map<String, String>> listVideos() throws Exception {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath:/static/videos/*.mp4");

        List<Map<String, String>> videos = new ArrayList<>();
        for (Resource resource : resources) {
            String filename = resource.getFilename();
            if (filename == null) continue;
            Map<String, String> item = new HashMap<>();
            item.put("name", sanitizeName(filename));
            item.put("url", "/videos/" + filename);
            videos.add(item);
        }
        return videos;
    }

    private String sanitizeName(String filename) {
        String name = filename;
        if (name.toLowerCase().endsWith(".mp4")) {
            name = name.substring(0, name.length() - 4);
        }
        // 将下划线替换为空格，粗略美化
        name = name.replace('_', ' ');
        return name;
    }
}