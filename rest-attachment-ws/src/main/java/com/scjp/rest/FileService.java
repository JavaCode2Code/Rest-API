package com.scjp.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.List;

@Path("/fileService")
@Service
public class FileService {

	private static final String FILE_PATH = "D:\\Projects\\datafile\\uploaded\\uploded.pdf";
@Path("/upload")
@POST
public void upload(List<Attachment> attachments) throws IOException {
	System.out.println("******File-Successful-uploaded*********");
	for (Attachment attachment : attachments){
		copyFile(attachment.getDataHandler().getInputStream());

	}
}
@GET
@Path("/download")
public Response download(){
	File file = new File(FILE_PATH);
    Response.ResponseBuilder  responseBuilder = Response.ok(file);
	responseBuilder.header("Content-Disposition", "attachment; filename=download.pdf");
	return responseBuilder.build();
}
	private void copyFile(InputStream inputStream) throws FileNotFoundException, IOException {
		OutputStream out = null;
		int read = 0;
		byte[] bytes = new byte[1024];

		out = new FileOutputStream(new File(FILE_PATH));
		while ((read = inputStream.read(bytes)) != -1) {
			out.write(bytes, 0, read);
		}
		out.flush();
		out.close();	
	}

}