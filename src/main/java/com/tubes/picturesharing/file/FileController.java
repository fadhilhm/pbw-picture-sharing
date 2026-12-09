package com.tubes.picturesharing.file;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FileController {

    @Autowired
    private FileService fileService;

    @GetMapping("/uploads/{folder}/{image:.+}")
    @ResponseBody
    public ResponseEntity<Resource> serveFile(
            @PathVariable String folder,
            @PathVariable String image
    ) {
        Resource file = fileService.loadImageAsResource(folder, image);

        if (file == null) return ResponseEntity.notFound().build();
        else return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("image/webp"))
                .body(file);
    }
}