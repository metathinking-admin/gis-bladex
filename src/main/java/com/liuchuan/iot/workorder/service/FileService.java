package com.liuchuan.iot.workorder.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class FileService {

	private final Path fileStorageLocation;
	@Value("${file.uploadFolder}")
	private String uploadFolder;
	public FileService() {
		// 指定文件存储目录，这里设置为项目目录下的"uploads"文件夹
		this.fileStorageLocation =null; //Paths.get(uploadFolder).toAbsolutePath().normalize();

		/*try {
			Files.createDirectories(this.fileStorageLocation);
		} catch (Exception ex) {
			throw new RuntimeException("无法创建文件存储目录", ex);
		}*/
	}

	@PostConstruct
	public void init() {

	}



	public List<Path> listAllFiles() throws IOException {
		try (Stream<Path> paths = Files.walk(this.fileStorageLocation, 1)) {
			return paths
				.filter(path -> !path.equals(this.fileStorageLocation))
				.filter(Files::isRegularFile)
				.collect(Collectors.toList());
		}
	}

	public List<Path> searchFiles(String keyword) throws IOException {
		try (Stream<Path> paths = Files.walk(this.fileStorageLocation, 1)) {
			return paths
				.filter(path -> !path.equals(this.fileStorageLocation))
				.filter(Files::isRegularFile)
				.filter(path -> path.getFileName().toString().contains(keyword))
				.collect(Collectors.toList());
		}
	}

	public Resource loadFileAsResource(String fileName) {
		try {
			Path filePath =Paths.get(fileName); //this.fileStorageLocation.resolve(fileName).normalize();
			Resource resource = new UrlResource(filePath.toUri());

			if (resource.exists()) {
				return resource;
			} else {
				throw new RuntimeException("文件未找到: " + fileName);
			}
		} catch (MalformedURLException ex) {
			throw new RuntimeException("文件读取错误: " + fileName, ex);
		}
	}
}
