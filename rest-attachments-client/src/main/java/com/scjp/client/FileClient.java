package com.scjp.client;

import jakarta.ws.rs.core.Response;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.ContentDisposition;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class FileClient {

	public static void main(String[] args) throws FileNotFoundException {

		WebClient client = WebClient.create("http://localhost:8080/restattachments/services/fileService/upload");
		client.type("multipart/form-data");
		ContentDisposition cd = new ContentDisposition("attachement;filename=resume.pdf");

		Attachment attachement = new Attachment("root",
				new FileInputStream(new File("C:\\Users\\Sateesh\\OneDrive\\Desktop\\files\\upload\\resume.pdf")), cd);

		Response response=client.post(attachement);
		System.out.println("Modified file "+response.getStatus());

	}

}