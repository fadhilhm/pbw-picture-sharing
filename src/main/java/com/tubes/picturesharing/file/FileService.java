package com.tubes.picturesharing.file;

import com.tubes.picturesharing.account.Account;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import com.tubes.picturesharing.post.Post;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class    FileService {

    private static final String UPLOAD_DIR = "uploads";

    public String saveImage(Account uploader, MultipartFile image, String folder) {
        if (image == null || image.isEmpty()) {
            return null;
        }

        try {
            BufferedImage bufferedImage = ImageIO.read(image.getInputStream());
            if (bufferedImage == null) {
                throw new IllegalArgumentException("Unsupported or corrupted image file");
            }

            Path uploadDirectory = Paths.get(UPLOAD_DIR, folder);
            Files.createDirectories(uploadDirectory);

            String fileName = uploader.getId() + "_" + UUID.randomUUID() + ".webp";
            Path targetPath = uploadDirectory.resolve(fileName);

            boolean writerFound = ImageIO.write(bufferedImage, "webp", targetPath.toFile());
            if (!writerFound) {
                throw new IOException("No WebP ImageWriter found");
            }

            return "/" + UPLOAD_DIR + "/" + folder + "/" + fileName;
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to convert and store image in " + folder, e);
        }
    }

    public String saveImage(Post post,MultipartFile image,String folder){
        if (image == null || image.isEmpty()) {
            return null;
        }

        try {
            BufferedImage bufferedImage = ImageIO.read(image.getInputStream());
            if (bufferedImage == null) {
                throw new IllegalArgumentException("Unsupported or corrupted image file");
            }

            Path uploadDirectory = Paths.get(UPLOAD_DIR, folder);
            Files.createDirectories(uploadDirectory);

            String fileName = post.getAccount().getId() + "_" + post.getId() + "_" + UUID.randomUUID() + ".webp";
            Path targetPath = uploadDirectory.resolve(fileName);

            boolean writerFound = ImageIO.write(bufferedImage, "webp", targetPath.toFile());
            if (!writerFound) {
                throw new IOException("No WebP ImageWriter found");
            }

            return "/" + UPLOAD_DIR + "/" + folder + "/" + fileName;
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to convert and store image in " + folder, e);
        }
    }

    public void deleteImage(String imageUrl) {
        String urlPrefix = "/" + UPLOAD_DIR + "/";
        if (imageUrl == null || !imageUrl.startsWith(urlPrefix)) {
            return;
        }

        try {
            String relativePath = imageUrl.substring(urlPrefix.length());
            Path filePath = Paths.get(UPLOAD_DIR, relativePath);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to delete image: " + imageUrl, e);
        }
    }

    public Resource loadImageAsResource(String folder, String filename) {
        try {
            Path filePath = Paths.get(UPLOAD_DIR, folder, filename);
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() || resource.isReadable())
                return resource;
            else
                throw new RuntimeException("Could not read file: " + "/" + UPLOAD_DIR + "/" + folder + "/" + filename);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Could not read file: " + "/" + UPLOAD_DIR + "/" + folder + "/" + filename, e);
        }
    }
}