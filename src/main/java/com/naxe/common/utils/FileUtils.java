package com.naxe.common.utils;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.FileCopyUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

@Slf4j
public class FileUtils {

    private FileUtils() {
    }

    public static String addDirectorySuffix(String directory, String suffix) {
        if (StringUtils.isNotEmpty(directory) && !directory.endsWith(suffix)) {
            return directory + suffix;
        }

        return directory;
    }

    public static File convertToFile(String dictionary, MultipartFile uploadFile) throws IOException {
        File rawFile = new File(dictionary + uploadFile.getOriginalFilename());
        FileUtils.createDirectoryIfNotExists(dictionary);
        FileCopyUtils.copy(uploadFile.getBytes(), rawFile);
        return rawFile;
    }

    public static void createDirectoryIfNotExists(final String directoryPath) {
        if (StringUtils.isEmpty(directoryPath)) {
            return;
        }

        Path directory = Paths.get(directoryPath);
        if (!Files.exists(directory)) {
            try {
                // Create the directory
                Files.createDirectories(directory);
            } catch (IOException e) {
                log.warn("Failed to create directory {}.Error: ", directory, e);
            }
        }
    }

    public static void delete(String dirPath) {
        if (ObjectUtils.isEmpty(dirPath)) {
            return;
        }
        try (Stream<Path> paths = Files.list(Paths.get(dirPath))) {
            paths.filter(Files::isRegularFile) // Only files, not directories
                .forEach(path -> {
                    try {
                        Files.delete(path);
                        log.info("Finally deleted >>> {}", path);
                    } catch (IOException e) {
                        log.error("Failed to delete path=[{}] -- exception >>> {}", path, e.getMessage());
                    }
                });
        } catch (Exception ex) {
            log.error("Delete files from dirPath=[{}] exception >>> ", dirPath, ex);
        }
    }

    public static void delete(List<File> files) {
        if (files == null) {
            return;
        }
        for (File file : files) {
            delete(file);
        }
    }

    public static void delete(final File file) {
        log.info("Deleting file {}", file);
        if (file != null) {
            file.delete();
        }
        log.info("Delete success");
    }

    @SneakyThrows
    public static void writeStringToFile(String filePath, String content) {
        // Chuyển đổi đường dẫn file thành đối tượng Path
        Path path = Paths.get(filePath);

        // Kiểm tra xem file có tồn tại hay không
        if (!Files.exists(path)) {
            // Nếu file chưa tồn tại, tạo file mới và ghi nội dung
            Files.writeString(path, content);
            log.info("[writeStringToFile]__New file created filePath=[{}]", filePath);
        } else {
            // Nếu file đã tồn tại, ghi đè nội dung
            Files.writeString(path, content);
            log.info("[writeStringToFile]__File existed. Override content filePath=[{}]", filePath);
            // Nếu muốn thêm nội dung thay vì ghi đè, sử dụng:
            // Files.writeString(path, content, StandardOpenOption.APPEND);
        }
    }
}
