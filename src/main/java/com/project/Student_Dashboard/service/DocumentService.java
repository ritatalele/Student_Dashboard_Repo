package com.project.Student_Dashboard.service;

import java.time.LocalDateTime;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Document;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.repo.DocumentRepository;

@Service
public class DocumentService {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private DocumentRepository documentRepo;

    public void upload(MultipartFile file, AuthUser user) throws Exception {

    	
        // Create uploads folder if not exists
        Files.createDirectories(Paths.get(UPLOAD_DIR));

        // Unique file name
        //Prevents file overwrite
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // Full file path
        Path filePath = Paths.get(UPLOAD_DIR + fileName);

        // Save file to disk
        Files.write(filePath, file.getBytes());

        // Save metadata to DB
        Document doc = new Document();
        doc.setFileName(file.getOriginalFilename());
        doc.setFileType(file.getContentType());
        doc.setFilePath(filePath.toString());
        doc.setUser(user);
        doc.setUploadedAt(LocalDateTime.now());

        documentRepo.save(doc);
    }

	public List<Document> getDocumentsByUser(AuthUser user) {
		return documentRepo.findByUser(user);
		
	}
	
}
