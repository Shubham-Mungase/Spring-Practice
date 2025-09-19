package com.fileupload.helper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileUpload {
	//public final String UPLOAD_DIR="G:\\Spring-codes-tool-eclipse\\SpringBootFileUploading\\src\\main\\resources\\static\\Image";
	public final String UPLOAD_DIR= new ClassPathResource("static/Image").getFile().getAbsolutePath();
	
	public FileUpload() throws IOException{
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public boolean uploadFile(MultipartFile part)
	{
		boolean f=false;
		try {
//			InputStream fin=part.getInputStream();
//			byte data[]=new byte[fin.available()];
//			fin.read(data);
//			FileOutputStream fout=new FileOutputStream(UPLOAD_DIR+File.separator+part.getOriginalFilename());
//			fout.write(data);
//			fout.flush();
//			fout.close();
			
			
			Files.copy(part.getInputStream(), Paths.get(UPLOAD_DIR+File.separator+part.getOriginalFilename()),StandardCopyOption.REPLACE_EXISTING);
			f=true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	}




	
}
