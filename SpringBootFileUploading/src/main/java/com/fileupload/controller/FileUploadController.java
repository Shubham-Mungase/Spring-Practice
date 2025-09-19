package com.fileupload.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fileupload.SpringBootFileUploadingApplication;
import com.fileupload.helper.FileUpload;

@RestController
public class FileUploadController {

    private final SpringBootFileUploadingApplication springBootFileUploadingApplication;

	@Autowired
	private FileUpload fileUpload;

    FileUploadController(SpringBootFileUploadingApplication springBootFileUploadingApplication) {
        this.springBootFileUploadingApplication = springBootFileUploadingApplication;
    }
	@PostMapping(value="/uploadfile",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile part)
	{
		System.out.println("File Name="+part.getName());
		System.out.println("File Size"+part.getSize());
		System.out.println("Orignal File Name="+part.getOriginalFilename());
		System.out.println("context"+part.getContentType());
		
		try {
			
			if(part.isEmpty())
			{
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Request Must content file");
			}
//			if(part.getContentType().equals("image/jpeg"))
//			{
//				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Only jpeg images are allowed");
//				
//			}
			
			if(fileUpload.uploadFile(part))
			{
				//return ResponseEntity.ok("File iS successfuly Uploaded")
				return ResponseEntity.ok(ServletUriComponentsBuilder.fromCurrentContextPath().path("/Image/").path(part.getOriginalFilename()).toUriString());
			}
			else
			{
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Somthing went wrong try again");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ResponseEntity.ok("Working");
		
	}
}
